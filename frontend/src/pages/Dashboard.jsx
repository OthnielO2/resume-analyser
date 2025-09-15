import { useState } from "react";
import { useNavigate } from "react-router-dom";

export default function Dashboard() {
  const [file, setFile] = useState(null);
  const [jobDescription, setJobDescription] = useState("");
  const [result, setResult] = useState(null);
  const navigate = useNavigate();

  const handleFileChange = (e) => {
    setFile(e.target.files[0]);
  };

  const handleUpload = async () => {
    if (!file) {
      alert("Please select a file first!");
      return;
    }

    if (!jobDescription || !jobDescription.trim()) {
      alert("Please enter a job description!");
      return;
    }

    const token = localStorage.getItem("token");
    if (!token) {
      alert("You must be logged in!");
      return;
    }

    const formData = new FormData();
    formData.append("file", file);

    try {
      const res = await fetch("http://localhost:8080/api/resume/upload", {
        method: "POST",
        headers: {
          "Authorization": `Bearer ${token}`
        },
        body: formData
      });

      if (res.ok) {
        // Parse saved resume with id
        const savedResume = await res.json();

        // If resume upload succeeded, also upload the job description
        const jobData = new FormData();
        const generatedTitle = `Job - ${new Date().toISOString()}`;
        jobData.append("title", generatedTitle);
        jobData.append("description", jobDescription);

        const jobRes = await fetch("http://localhost:8080/api/job/upload", {
          method: "POST",
          headers: {
            "Authorization": `Bearer ${token}`
          },
          body: jobData
        });

        if (jobRes.ok) {
          const savedJob = await jobRes.json();

          // Call match API with saved ids
          const matchRes = await fetch("http://localhost:8080/api/match", {
            method: "POST",
            headers: {
              "Content-Type": "application/json",
              "Authorization": `Bearer ${token}`
            },
            body: JSON.stringify({ resumeId: savedResume.id, jobId: savedJob.id })
          });

          if (matchRes.ok) {
            const match = await matchRes.json();
            setResult(match);
          } else {
            const mErr = await matchRes.text();
            alert(`Match failed: ${mErr || matchRes.status}`);
          }
        } else {
          const jobErr = await jobRes.text();
          alert(`Resume uploaded, but job upload failed: ${jobErr || jobRes.status}`);
        }
      } else {
        const errText = await res.text();
        alert(`Upload failed: ${errText || res.status}`);
      }
    } catch (e) {
      console.error("Upload error", e);
      alert(`Network or server error: ${e.message}`);
    }
  };

  const handleLogout = () => {
    localStorage.removeItem("token");
    navigate("/", { replace: true });
  };

  return (
    <div className="flex flex-col items-center justify-center min-h-screen bg-gray-100">
      <div className="w-96 flex justify-between items-center mb-4">
        <h1 className="text-2xl font-bold">Dashboard</h1>
        <button onClick={handleLogout} className="px-3 py-1 bg-gray-700 text-white rounded hover:bg-gray-800">Logout</button>
      </div>

      <div className="bg-white p-6 rounded-lg shadow-md w-96 flex flex-col items-center">
        <input
          type="file"
          accept=".pdf,.doc,.docx"
          onChange={handleFileChange}
          className="mb-4"
        />

        <textarea
          placeholder="Paste job description here..."
          value={jobDescription}
          onChange={(e) => setJobDescription(e.target.value)}
          className="w-full mb-4 p-2 border rounded h-32"
        />

        <button
          onClick={handleUpload}
          className="w-full bg-blue-600 text-white py-2 rounded hover:bg-blue-700"
        >
          Upload Resume
        </button>
        {result && (
          <div className="w-full mt-4 p-3 border rounded bg-gray-50">
            <div className="mb-2"><span className="font-semibold">Match:</span> {result.matchPercentage?.toFixed(1)}%</div>
            <div>
              <div className="font-semibold mb-1">Missing keywords:</div>
              {Array.isArray(result.missingSkills) && result.missingSkills.length > 0 ? (
                <ul className="list-disc list-inside text-sm text-gray-700">
                  {result.missingSkills.sort().map((k, idx) => (
                    <li key={idx}>{k}</li>
                  ))}
                </ul>
              ) : (
                <div className="text-sm text-green-700">None 🎉</div>
              )}
            </div>
          </div>
        )}
      </div>
    </div>
  );
}
