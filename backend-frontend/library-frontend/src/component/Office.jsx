import { useState } from "react";
import axios from "axios";
import LibraryButton from "./LibraryButton";

function Office() {
    const [officeName, setOfficeName] = useState("");
    const [officeNmbr, setOfficeNmbr] = useState("");
    const [officeNumberToDelete, setOfficeNumberToDelete] = useState("");

    async function saveOffice() {
        try {
            const response = await axios.post("http://localhost:8082/api/offices/save", {
                name: officeName,
                officeNumber: Number(officeNmbr)
            });
            if (response.status === 200) {
                alert("Saved successfully");
                setOfficeName("");
                setOfficeNmbr("");
            }
        } catch (error) {
            alert(error.response ? error.response.data : "Server not reachable");
        }
    }

    async function deleteOffice() {
        try {
            const response = await axios.get("http://localhost:8082/api/offices/all");
            const office = response.data.find(
                office => office.officeNumber === Number(officeNumberToDelete)
            );

            if (!office) {
                alert("Office not found");
                return;
            }

            await axios.delete(`http://localhost:8082/api/offices/delete/${office.id}`);
            alert("Office deleted successfully");
            setOfficeNumberToDelete("");
        } catch (error) {
            alert(error.response ? error.response.data : "Server not reachable");
        }
    }

    return (
        <div>
            <h1>SAVE OFFICE</h1>

            <label>Office Name:</label>
            <br />
            <input type="text" value={officeName} onChange={e => setOfficeName(e.target.value)} />
            <br />

            <label>Office Number:</label>
            <br />
            <input type="text" value={officeNmbr} onChange={e => setOfficeNmbr(e.target.value)} />
            <br />

            <LibraryButton buttonAction={saveOffice} buttonLabel="SAVE" />

            <h2>DELETE OFFICE</h2>

            <label>Office Number:</label>
            <br />
            <input type="text" value={officeNumberToDelete} onChange={e => setOfficeNumberToDelete(e.target.value)} />
            <br />

            <LibraryButton buttonAction={deleteOffice} buttonLabel="DELETE" />
        </div>
    );
}

export default Office;