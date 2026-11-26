import { Link } from "react-router";

function LibraryHeader() {
    return (
        <nav>
            <Link to="/main" style={{ paddingRight: "10px" }}>DASHBOARD</Link>
            <Link to="/login" style={{ paddingRight: "10px" }}>LOGIN</Link>
            <Link to="/office" style={{ paddingRight: "10px" }}>OFFICE</Link>
        </nav>
    );
}

export default LibraryHeader;