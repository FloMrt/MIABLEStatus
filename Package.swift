// swift-tools-version: 6.0

import PackageDescription

let package = Package(
    name: "MIABLEStatus",
    platforms: [
        .iOS(.v17),
        .macOS(.v14),
    ],
    products: [
        // An xtool project should contain exactly one library product,
        // representing the main app.
        .library(
            name: "MIABLEStatus",
            targets: ["MIABLEStatus"]
        ),
    ],
    targets: [
        .target(
            name: "MIABLEStatus"
        ),
    ]
)
