# 12 — TCP audio and video file transfer (Java)
Same byte-transfer code as experiment 10. `javac *.java`.
Audio: `java FileServer received.mp3` then `java FileClient localhost audio.mp3` in another terminal.
Video: restart server with `java FileServer received.mp4`, then `java FileClient localhost video.mp4`.
Supply your own media files; sample_input.txt is available for testing. Verify `sha256sum audio.mp3 received.mp3` (or MP4 filenames). `transferTo` copies file bytes, not text or playback streaming. Wireshark: `tcp.port == 8080`.

Run from this folder. Compile with `javac *.java` (JDK 11+). Use the server LAN IP instead of `localhost` on two physical hosts. Wireshark: capture on `lo` for localhost or actual Ethernet/Wi-Fi interface for LAN. If port 8080 is busy, add `-Dport=38080` after `java` on both sides and update the filter.
