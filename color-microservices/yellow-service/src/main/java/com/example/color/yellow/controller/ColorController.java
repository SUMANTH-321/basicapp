package com.example.color.yellow.controller;

import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ColorController {
    @GetMapping(value = "/yellow", produces = MediaType.TEXT_HTML_VALUE)
    public String show() {
        return """<!doctype html>
<html lang="en">
<head>
  <meta charset="utf-8" />
  <meta name="viewport" content="width=device-width, initial-scale=1" />
  <title>Yellow</title>
  <style>
    html, body { height: 100%; margin: 0; }
    body {
      display: flex; align-items: center; justify-content: center;
      font-family: system-ui, -apple-system, Segoe UI, Roboto, Helvetica, Arial, sans-serif;
      background: #ffc107;
      color: #111;
    }
    .card { background: rgba(255,255,255,.85); padding: 2rem 3rem; border-radius: 1.25rem; box-shadow: 0 10px 25px rgba(0,0,0,.15); }
    h1 { margin: 0; font-size: 3rem; letter-spacing: .05em; }
    p { margin: .5rem 0 0; opacity: .75; }
  </style>
</head>
<body>
  <div class="card">
    <h1>Yellow</h1>
    <p>Service is running.</p>
  </div>
</body>
</html>
""";
    }
}
