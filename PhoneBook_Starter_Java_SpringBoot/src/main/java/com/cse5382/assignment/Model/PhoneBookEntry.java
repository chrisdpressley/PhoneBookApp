package com.cse5382.assignment.Model;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.Objects;




import javax.persistence.*;



@Entity
@Table(name="phonebook")
public class PhoneBookEntry   {

  @Column
  private String name = null;


  @Column
  @Id
  private String phoneNumber = null;

  public PhoneBookEntry name(String name) {
    this.name = name;
    return this;
  }


    public String getName() {
    return name;
  }

  public void setName(String name) {
    if (name == null || name.trim().isEmpty()) {
      throw new IllegalArgumentException("Name cannot be empty.");
    }

    Pattern pattern = Pattern.compile(
            "^\\s*" +
                    "(" +
                    // Format: Last, First [Middle or Initial]
                    "([A-Z][a-z]*(?:[’'][A-Z][a-z]+)?(?:-[A-Z][a-z]+)?)\\s*,\\s*" + // Last name with optional ' or -
                    "([A-Z][a-z]+)" +                                               // First name
                    "(\\s+([A-Z]\\.|[A-Z][a-z]+))?" +                               // Optional middle name or initial
                    "|" +
                    // Format: First Last [Middle or Initial]
                    "([A-Z][a-z]+)\\s+" +                                           // First name
                    "([A-Z][a-z]*(?:[’'][A-Z][a-z]+)?(?:-[A-Z][a-z]+)?)" +          // Last name with optional ' or -
                    "(\\s+([A-Z]\\.|[A-Z][a-z]+))?" +                               // Optional middle name or initial
                    "|" +
                    // Single names
                    "([A-Z][a-z]*(?:[’'][A-Z][a-z]+)?(?:-[A-Z][a-z]+)?)" +          // One-part name (e.g., Cher)
                    ")" +
                    "\\s*$"
    );

    Matcher matcher = pattern.matcher(name);

    if (matcher.matches()) {
      this.name = name;
    } else {
      throw new IllegalArgumentException("Name doesn't match expected format: " + name);
    }
  }

  public PhoneBookEntry phoneNumber(String phoneNumber) {
    this.phoneNumber = phoneNumber;
    return this;
  }


    public String getPhoneNumber() {
    return phoneNumber;
  }

  public void setPhoneNumber(String phoneNumber) {
    if (phoneNumber == null || phoneNumber.trim().isEmpty()) {
      throw new IllegalArgumentException("Phone number cannot be empty.");
    }

    // Reject unformatted 10-digit strings (7031111234)
    if (phoneNumber.matches("^\\d{10}$")) {
      throw new IllegalArgumentException("Phone number must include formatting characters.");
    }

    // Reject area codes with leading 0 or 1 ((001), (123))
    if (phoneNumber.matches("^\\(0\\d{2}\\).*") || phoneNumber.matches("^\\(1\\d{2}\\).*")) {
      throw new IllegalArgumentException("Invalid area code.");
    }

    // Reject specific invalid prefixes
    if (phoneNumber.matches("^\\+0\\d.*") || phoneNumber.matches("^\\+1\\d{2,}.*")) {
      throw new IllegalArgumentException("Invalid international dialing prefix.");
    }

    Pattern naRegex = Pattern.compile(
            "^(" +
                    // 1. Full 10-digit (with optional '1' prefix) using various separators or parentheses
                    "(1[\\s.-]?)?" +                     // Optional '1' country code
                    "(\\(\\d{3}\\)|\\d{3})" +            // Area code with or without parentheses
                    "[\\s.-]?" +                         // Optional separator
                    "\\d{3}" +                           // First part of subscriber number
                    "[\\s.-]?" +                         // Optional separator
                    "\\d{4}" +                           // Second part of subscriber number
                    "|" +
                    // 2. Local 7-digit number (123-4567 or 123.4567)
                    "\\d{3}[-.]\\d{4}" +
                    ")$"
    );

    // International (+44 20 1234 5678 or 011 44 20 1234 5678)
    Pattern intlRegex = Pattern.compile(
            "^(\\+\\d{1,3}|011\\s\\d{1,3})[\\s.-]?\\(?\\d{1,4}\\)?([\\s.-]?\\d{2,4}){2,3}$"
    );

    // Internal extensions (12345)
    Pattern extensionRegex = Pattern.compile("^\\d{5}$");

    // Dotted 5.5 format (12345.12345)
    Pattern dottedRegex = Pattern.compile("^\\d{5}\\.\\d{5}$");

    // Match
    if ( naRegex.matcher(phoneNumber).matches() || intlRegex.matcher(phoneNumber).matches() ||
                    extensionRegex.matcher(phoneNumber).matches() || dottedRegex.matcher(phoneNumber).matches()) {
      this.phoneNumber = phoneNumber;
    } else {
      throw new IllegalArgumentException("Phone number does not match expected format: " + phoneNumber);
    }
  }


  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    PhoneBookEntry phoneBookEntry = (PhoneBookEntry) o;
    return Objects.equals(this.name, phoneBookEntry.name) &&
        Objects.equals(this.phoneNumber, phoneBookEntry.phoneNumber);
  }

  @Override
  public int hashCode() {
    return Objects.hash(name, phoneNumber);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class PhoneBookEntry {\n");
    
    sb.append("    name: ").append(toIndentedString(name)).append("\n");
    sb.append("    phoneNumber: ").append(toIndentedString(phoneNumber)).append("\n");
    sb.append("}");
    return sb.toString();
  }

  private String toIndentedString(Object o) {
    if (o == null) {
      return "null";
    }
    return o.toString().replace("\n", "\n    ");
  }


}
