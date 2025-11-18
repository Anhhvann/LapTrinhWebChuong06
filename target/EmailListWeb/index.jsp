<%@ include file="header.html" %>

<h1>Survey</h1>
<p>If you have a moment, we'd appreciate it if you would fill out this survey.</p>

<form action="emailList" method="post">
    <input type="hidden" name="action" value="add">

    <fieldset>
        <legend class="section-title">Your information:</legend>

        <label for="fname">First Name:</label>
        <input type="text" id="fname" name="firstName" required><br>

        <label for="lname">Last Name:</label>
        <input type="text" id="lname" name="lastName" required><br>

        <label for="email">Email:</label>
        <input type="email" id="email" name="email" required><br>

        <label for="dob">Date of Birth:</label>
        <input type="date" id="dob" name="dob">
    </fieldset>

    <fieldset>
        <legend class="section-title">How did you hear about us?</legend>

        <label class="inline">
            <input type="radio" name="hear" value="Search engine" checked>
            Search engine
        </label>
        <label class="inline">
            <input type="radio" name="hear" value="Word of mouth">
            Word of mouth
        </label>
        <label class="inline">
            <input type="radio" name="hear" value="Social Media">
            Social Media
        </label>
        <label class="inline">
            <input type="radio" name="hear" value="Other">
            Other
        </label>
    </fieldset>

    <fieldset>
        <legend class="section-title">Would you like to receive announcements about new CDs and special offers?</legend>

        <label class="inline">
            <input type="checkbox" name="like">
            YES, I'd like that.
        </label>
        <label class="inline">
            <input type="checkbox" name="email-ann">
            YES, please send me email announcements.
        </label>
    </fieldset>

    <p>Please contact me by:
        <select name="contact" id="contact">
            <option value="email">Email or postal mail</option>
            <option value="emailonly">Email only</option>
            <option value="post">Postal mail</option>
        </select>
    </p>

    <button type="submit">Submit</button>
</form>

<%@ include file="footer.html" %>
