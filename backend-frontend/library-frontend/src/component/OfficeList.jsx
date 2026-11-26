import { useState, useEffect } from "react";
import axios from "axios";
import LibraryButton from "./LibraryButton";

function OfficeList() {
    const [offices, setOffices] = useState([]);
    const [searchText, setSearchText] = useState("");

    async function loadOffices() {
        try {
            const response = await axios.get("http://localhost:8082/api/offices/all");
            setOffices(response.data);
        } catch (error) {
            alert("Server not reachable");
        }
    }

    useEffect(() => {
        loadOffices();
    }, []);

    async function deleteOffice(id) {
        if (!window.confirm("Do you want to delete this office?")) {
            return;
        }
        try {
            await axios.delete(`http://localhost:8082/api/offices/delete/${id}`);
            alert("Office deleted successfully");
            loadOffices();
        } catch (error) {
            alert(error.response ? error.response.data : "Server not reachable");
        }
    }

    const filteredOffices = offices.filter(office =>
        office.name.toLowerCase().includes(searchText.toLowerCase()) ||
        String(office.officeNumber).includes(searchText)
    );

    return (
        <div>
            <h1>OFFICES</h1>

            <label>Search by office name or office number:</label>
            <br />
            <input type="text" value={searchText} onChange={e => setSearchText(e.target.value)} />
            <br />
            <br />

            <table border="1" style={{ margin: "0 auto", borderCollapse: "collapse" }}>
                <thead>
                    <tr>
                        <th style={{ padding: "8px 16px" }}>Office Name</th>
                        <th style={{ padding: "8px 16px" }}>Office Number</th>
                        <th style={{ padding: "8px 16px" }}>Action</th>
                    </tr>
                </thead>
                <tbody>
                    {filteredOffices.length === 0 ? (
                        <tr>
                            <td colSpan="3" style={{ padding: "8px 16px" }}>No office found</td>
                        </tr>
                    ) : (
                        filteredOffices.map(office => (
                            <tr key={office.id}>
                                <td style={{ padding: "8px 16px" }}>{office.name}</td>
                                <td style={{ padding: "8px 16px" }}>{office.officeNumber}</td>
                                <td style={{ padding: "8px 16px" }}>
                                    <LibraryButton buttonAction={() => deleteOffice(office.id)} buttonLabel="DELETE" />
                                    <LibraryButton buttonLabel="UPDATE" />
                                </td>
                            </tr>
                        ))
                    )}
                </tbody>
            </table>
        </div>
    );
}

export default OfficeList;