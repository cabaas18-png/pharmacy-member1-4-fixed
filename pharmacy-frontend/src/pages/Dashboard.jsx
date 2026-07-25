import { useAuth } from '../context/AuthContext';

export default function Dashboard() {
  const { user } = useAuth();

  return (
    <div className="module-page">
      <h1>Welcome, {user?.username}</h1>
      <p className="muted">
        Use the navigation above to record prescriptions, process sales, or view monthly reports.
      </p>
    </div>
  );
}
