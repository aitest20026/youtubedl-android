package com.yausername.youtubedl_android

import org.gradle.api.Project
import org.gradle.api.publish.PublishingExtension
import org.gradle.kotlin.dsl.get
import org.gradle.kotlin.dsl.getByType
import org.gradle.plugins.signing.SigningExtension

internal fun Project.configureSigning() {
    val publishing = extensions.getByType<PublishingExtension>()

    // Signing is skipped when no GPG key is configured. JitPack has none, and an
    // unconditional sign task made the whole publication fail there, which is the
    // only reason this fork exists.
    if (System.getenv("SIGNING_KEY") == null) {
        logger.lifecycle("Signing skipped: no key configured")
        return
    }

    extensions.getByType<SigningExtension>().run {
        useGpgCmd()
        sign(publishing.publications["release"])
    }
}
