import { useState } from "react";
import { useNavigate } from "react-router";
import LibraryButton from "./LibraryButton";

function LibraryLogin() {
    const [userName, setUserName] = useState("");
    const [password, setPassword] = useState("");
    const navigate = useNavigate();

    function loginCheck() {
        if (userName === "admin" && password === "12345") {
            navigate("/main");
        } else {
            alert("Invalid user Name or password");
        }
    }

    return (
        <div>
            <div><h1>Sign In</h1></div>
            <label>Username:</label>
            <input type="text" placeholder="Enter your username" value={userName} onChange={e => setUserName(e.target.value)} />
            <br />
            <label>Password:</label>
            <input type="password" value={password} onChange={e => setPassword(e.target.value)} />
            <br />
            <div>
                <LibraryButton buttonLabel="LOGIN" buttonAction={loginCheck} />
            </div>
        </div>
    );
}

export default LibraryLogin;