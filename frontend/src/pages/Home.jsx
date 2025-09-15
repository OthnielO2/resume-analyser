import { Link } from "react-router-dom";

export default function Home() {
  return (
    <div className="flex flex-col items-center justify-center min-h-screen bg-gray-50">
      <h1 className="text-4xl font-bold text-blue-600 mb-6">
        Resume Analyser
      </h1>
      <p className="text-gray-700 mb-6">Match your resume to job descriptions instantly.</p>
      <div className="flex gap-4">
        <Link to="/login" className="px-4 py-2 bg-blue-600 text-white rounded-lg shadow hover:bg-blue-700">
          Login
        </Link>
        <Link to="/register" className="px-4 py-2 bg-gray-200 text-gray-700 rounded-lg shadow hover:bg-gray-300">
          Register
        </Link>
      </div>
    </div>
  );
}
