# Java Networking Search Exercises

**Name:** Zaki Ise  
**ID:** C6240387

Java implementations of Linear Search and Binary Search applied to networking scenarios.

## Exercises

### 1. Linear Search — IP Address (`LinearSearchIP.java`)
Searches for a given IP address in an unsorted array of LAN device addresses using manual Linear Search and displays its 1-based position.

- **Given IPs:** `"192.168.1.15"`, `"192.168.1.10"`, `"192.168.1.25"`, `"192.168.1.12"`, `"192.168.1.20"`
- **Sample Output:**
  ```text
  Enter IP address: 192.168.1.25
  Device found!
  IP Address: 192.168.1.25
  Position: 3
  ```
- **If not found:** `Device not found in the network`

### 2. Binary Search — Port Number (`BinarySearchPort.java`)
Searches for a given port number in a sorted array of registered service ports using manual Binary Search (without `Arrays.binarySearch()`) and displays its 1-based position.

| Position | Port | Service |
|---|---|---|
| 1 | 21 | FTP |
| 2 | 22 | SSH |
| 3 | 25 | SMTP |
| 4 | 53 | DNS |
| 5 | 80 | HTTP |
| 6 | 110 | POP3 |
| 7 | 143 | IMAP |
| 8 | 443 | HTTPS |
| 9 | 3306 | MySQL |

- **Sample Output:**
  ```text
  Enter port number: 443
  Port found!
  Port Number: 443
  Position: 8
  ```
- **If not found:** `Port not found`

## Comparison

| Feature | Linear Search | Binary Search |
|---|---|---|
| Searching method | One element at a time | Divides search area in half |
| Sorted array required | No | Yes |
| Worst-case time complexity | O(n) | O(log n) |
| Implementation | Simple | Moderately complex |
| Networking example | Finding an IP address | Finding a port number |
| Suitable for | Small or unsorted datasets | Large, sorted datasets |

## How to Compile and Run

```bash
javac LinearSearchIP.java BinarySearchPort.java
java LinearSearchIP
java BinarySearchPort
```
