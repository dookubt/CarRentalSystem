<%-- 
    Document   : owner_sidebar
    Created on : Nov 11, 2025, 8:39:51 AM
    Author     : phida
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%-- 
  This is the sidebar file for the Car Owner.
  It uses Bootstrap 5 (just like the manager page).
--%>

<style>
    /* CSS for Sidebar */
    .sidebar {
        position: fixed;
        top: 0;
        left: 0;
        height: 100vh;
        width: 250px; /* Same as .content's margin-left */
        background-color: #212529; /* Dark color */
        color: #fff;
        padding-top: 20px;
    }
    .sidebar .nav-link {
        color: #adb5bd; /* Gray text */
        padding: 10px 20px;
    }
    .sidebar .nav-link:hover {
        background-color: #343a40;
        color: #fff;
    }
    .sidebar .nav-link.active {
        background-color: #0d6efd; /* Primary blue */
        color: #fff;
    }
    .sidebar-header {
        text-align: center;
        margin-bottom: 20px;
        font-size: 24px;
        color: #fff;
    }
</style>

<div class="sidebar">
    <h3 class="sidebar-header">Car Owner</h3>
    <ul class="nav flex-column">
        <li class="nav-item">
            <a class="nav-link" href="#">
                <i class="fas fa-tachometer-alt"></i> Dashboard
            </a>
        </li>
        <li class="nav-item">
            <a class="nav-link active" href="rentalList"> <%-- Link to the manager page (active) --%>
                <i class="fas fa-tasks"></i> Manage Rentals
            </a>
        </li>
        <li class="nav-item">
            <a class="nav-link" href="#">
                <i class="fas fa-car"></i> Manage Cars
            </a>
        </li>
        <li class="nav-item">
            <a class="nav-link" href="#">
                <i class="fas fa-sign-out-alt"></i> Logout
            </a>
        </li>
    </ul>
</div>