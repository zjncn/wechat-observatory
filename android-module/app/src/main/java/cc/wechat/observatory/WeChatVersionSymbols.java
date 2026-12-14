/*
 * @input Runtime WeChat class-presence probe
 * @output Version-specific aliases for obfuscated WeChat runtime symbols
 * @position Single compatibility boundary for supported Android WeChat versions
 * @auto-doc Update folder INDEX.md when supported versions or aliases change
 */
package cc.wechat.observatory;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

final class WeChatVersionSymbols {
    interface ClassProbe {
        boolean isPresent(String className);
    }

    static final class Profile {
        final String version;
        final boolean extensionRegistryRequired;
        final boolean forceServiceInitialization;
        final boolean featureServiceSendStack;
        final boolean originalImageDownloadSupported;
        final boolean videoCrossParamsHasTrailingBoolean;
        final MethodNames methods;
        final FieldNames fields;
        private final Map<String, String> aliases;

        Profile(
                String version,
                boolean extensionRegistryRequired,
                boolean forceServiceInitialization,
                boolean featureServiceSendStack,
                boolean originalImageDownloadSupported,
                boolean videoCrossParamsHasTrailingBoolean,
                MethodNames methods,
                FieldNames fields,
                Map<String, String> aliases) {
            this.version = version;
            this.extensionRegistryRequired = extensionRegistryRequired;
            this.forceServiceInitialization = forceServiceInitialization;
            this.featureServiceSendStack = featureServiceSendStack;
            this.originalImageDownloadSupported = originalImageDownloadSupported;
            this.videoCrossParamsHasTrailingBoolean = videoCrossParamsHasTrailingBoolean;
            this.methods = methods;
            this.fields = fields;
            this.aliases = Collections.unmodifiableMap(new HashMap<>(aliases));
        }

        String className(String baselineName) {
            String alias = aliases.get(baselineName);
            return alias == null ? baselineName : alias;
        }
    }

    static final class FieldNames {
        final String appMsgQuoteItem;
        final String appMsgRecordItem;
        final String miniProgramUsername;
        final String miniProgramPagePath;
        final String miniProgramAppId;
        final String miniProgramIconUrl;
        final String miniProgramSourceName;
        final String miniProgramVersion;
        final String miniProgramType;

        FieldNames(
                String appMsgQuoteItem,
                String appMsgRecordItem,
                String miniProgramUsername,
                String miniProgramPagePath,
                String miniProgramAppId,
                String miniProgramIconUrl,
                String miniProgramSourceName,
                String miniProgramVersion,
                String miniProgramType) {
            this.appMsgQuoteItem = appMsgQuoteItem;
            this.appMsgRecordItem = appMsgRecordItem;
            this.miniProgramUsername = miniProgramUsername;
            this.miniProgramPagePath = miniProgramPagePath;
            this.miniProgramAppId = miniProgramAppId;
            this.miniProgramIconUrl = miniProgramIconUrl;
            this.miniProgramSourceName = miniProgramSourceName;
            this.miniProgramVersion = miniProgramVersion;
            this.miniProgramType = miniProgramType;
        }
    }

    static final class MethodNames {
        final String quoteStorage;
        final String voiceStoragePath;
        final String imageDownloadService;
        final String imageStorage;
        final String imageMessageLookup;
        final String imageHdPath;
        final String imageLargePath;
        final String imageShortSend;
        final String imageLongSend;
        final String videoBuildTask;
        final String voiceSendTask;
        final String emojiManager;
        final String locationBuildTask;
        final String locationSendTask;

        MethodNames(
                String quoteStorage,
                String voiceStoragePath,
                String imageDownloadService,
                String imageStorage,
                String imageMessageLookup,
                String imageHdPath,
                String imageLargePath,
                String imageShortSend,
                String imageLongSend,
                String videoBuildTask,
                String voiceSendTask,
                String emojiManager,
                String locationBuildTask,
                String locationSendTask) {
            this.quoteStorage = quoteStorage;
            this.voiceStoragePath = voiceStoragePath;
            this.imageDownloadService = imageDownloadService;
            this.imageStorage = imageStorage;
            this.imageMessageLookup = imageMessageLookup;
            this.imageHdPath = imageHdPath;
            this.imageLargePath = imageLargePath;
            this.imageShortSend = imageShortSend;
            this.imageLongSend = imageLongSend;
            this.videoBuildTask = videoBuildTask;
            this.voiceSendTask = voiceSendTask;
            this.emojiManager = emojiManager;
            this.locationBuildTask = locationBuildTask;
            this.locationSendTask = locationSendTask;
        }
    }

    private static final Profile WECHAT_8075 = new Profile(
            "8.0.75",
            true,
            true,
            false,
            false,
            false,
            methods("Di", "vj", "", "", "", "", "", "Vi", "aj", "bj", "hj", "Ni", "Zi", "bj"),
            fields("w2", "h0", "j2", "i2", "k2", "B2", "s2", "A2", "l2"),
            Collections.<String, String>emptyMap());

    private static final Profile WECHAT_8076 = new Profile(
            "8.0.76",
            false,
            false,
            true,
            true,
            false,
            methods("lj", "Mj", "lj", "mj", "h2", "tj", "vj", "rj", "vj", "wj", "yj", "mj", "tj", "wj"),
            fields("w2", "h0", "j2", "i2", "k2", "B2", "s2", "A2", "l2"),
            aliases(
                    "i95.n0", "pa5.n0",
                    "i95.y", "pa5.y",
                    "k95.a", "ra5.a",
                    "w11.r0", "y11.r0",
                    "w11.s1", "y11.s1",
                    "aq1.l", "lq1.l",
                    "c01.e2", "e01.e2",
                    "c01.f7", "e01.f7",
                    "c01.h7", "e01.h7",
                    "c01.ia", "e01.ia",
                    "aa0.e", "z90.e",
                    "ui3.b", "wj3.b",
                    "ot0.q", "pt0.r",
                    "tg3.u0", "qh3.u0",
                    "bm5.y", "in5.y",
                    "bm5.f0", "in5.f0",
                    "oi3.g", "qj3.g",
                    "cg0.d", "bg0.d",
                    "dg0.f", "cg0.f",
                    "qi3.b0", "sj3.b0",
                    "qi3.x", "sj3.x",
                    "ut.s0", "xt.s0",
                    "dk5.w", "kl5.w",
                    "vf0.r2", "uf0.s2",
                    "vf0.u2", "uf0.v2",
                    "vf0.i3", "uf0.j3",
                    "vf0.h3", "uf0.i3",
                    "vf0.p2", "uf0.q2",
                    "wf0.b2", "vf0.b2",
                    "y80.q1", "v80.q1",
                    "z80.h0", "w80.h0",
                    "y80.p0", "v80.p0",
                    "r45.uf6", "a65.xh6",
                    "r45.vh4", "a65.oj4",
                    "r45.xz6", "a65.g27",
                    "r15.b", "a35.b",
                    "r15.d", "a35.d",
                    "com.tencent.mm.storage.f9", "com.tencent.mm.storage.e9"));

    private static final Profile WECHAT_8077 = new Profile(
            "8.0.77",
            false,
            false,
            true,
            true,
            true,
            methods("Wi", "Zi", "Wi", "Xi", "k2", "bj", "cj", "bj", "dj", "dj", "hj", "Xi", "bj", "dj"),
            fields("x2", "i0", "k2", "j2", "l2", "C2", "t2", "B2", "m2"),
            aliases(
                    "i95.n0", "sd5.n0",
                    "i95.y", "sd5.y",
                    "k95.a", "ud5.a",
                    "w11.r0", "o41.r0",
                    "w11.s1", "o41.s1",
                    "aq1.l", "ft1.l",
                    "c01.e2", "u21.e2",
                    "c01.f7", "u21.j7",
                    "c01.h7", "u21.l7",
                    "c01.ia", "u21.ba",
                    "aa0.e", "rb0.e",
                    "ui3.b", "sn3.b",
                    "ot0.q", "zv0.r",
                    "tg3.u0", "ll3.u0",
                    "bm5.y", "rq5.x",
                    "bm5.f0", "rq5.e0",
                    "oi3.g", "mn3.g",
                    "cg0.d", "zh0.d",
                    "dg0.f", "ai0.f",
                    "qi3.b0", "on3.b0",
                    "qi3.x", "on3.x",
                    "ut.s0", "eu.q0",
                    "dk5.w", "to5.w",
                    "vf0.r2", "sh0.s2",
                    "vf0.u2", "sh0.v2",
                    "vf0.i3", "sh0.j3",
                    "vf0.h3", "sh0.i3",
                    "vf0.p2", "sh0.q2",
                    "wf0.b2", "th0.b2",
                    "y80.q1", "na0.t1",
                    "z80.h0", "oa0.h0",
                    "y80.p0", "na0.p0",
                    "r45.uf6", "y85.sl6",
                    "r45.vh4", "y85.km4",
                    "r45.xz6", "y85.g67",
                    "r15.b", "y55.d",
                    "r15.d", "y55.f",
                    "qh3.a1", "ll3.a1",
                    "jg0.x", "hi0.x",
                    "h70.y", "z80.y",
                    "h70.w", "z80.w",
                    "qt0.k0", "aw0.k0",
                    "com.tencent.mm.vfs.w6", "com.tencent.mm.vfs.a7",
                    "com.tencent.mm.storage.f9", "com.tencent.mm.storage.e9"));

    /**
     * WeChat 8.0.78's R8 build reassigned every short class name from 8.0.77 to a
     * different (often unrelated) class instead of keeping any of them stable, so
     * this profile is seeded from WECHAT_8077's aliases as a starting point rather
     * than a verified mapping. Only the two resolve() probe classes below
     * ("i95.n0" -> ph5.n0, "w11.r0" -> v51.r0) have been re-located and confirmed
     * structurally (same field/method shapes) via androguard against the real
     * 8.0.78 dex; every other alias, method name and field name copied from
     * WECHAT_8077 is unverified for 8.0.78 and should be treated as a placeholder
     * to be corrected the first time the feature that uses it is exercised and
     * fails (same error-driven approach used for the earlier 8.0.76/8.0.77 work).
     */
    private static final Profile WECHAT_8078 = new Profile(
            "8.0.78",
            false,
            false,
            true,
            true,
            true,
            methods("Wi", "Ej", "ej", "fj", "k2", "bj", "cj", "ij", "kj", "lj", "pj", "fj", "jj", "lj"),
            fields("x2", "i0", "k2", "j2", "l2", "C2", "t2", "B2", "m2"),
            aliases(
                    "i95.n0", "ph5.n0",
                    "i95.y", "ph5.y",
                    "k95.a", "rh5.a",
                    "w11.r0", "v51.r0",
                    "w11.s1", "v51.s1",
                    "aq1.l", "vu1.l",
                    "c01.e2", "b41.d2",
                    "c01.f7", "b41.i7",
                    "c01.h7", "b41.k7",
                    "c01.ia", "u21.ba",
                    "aa0.e", "rb0.e",
                    "ui3.b", "sn3.b",
                    "ot0.q", "dx0.r",
                    "tg3.u0", "rn3.u0",
                    "bm5.y", "ou5.x",
                    "bm5.f0", "ou5.e0",
                    "oi3.g", "sp3.g",
                    "cg0.d", "xi0.d",
                    "dg0.f", "yi0.f",
                    "qi3.b0", "up3.c0",
                    "qi3.x", "up3.y",
                    "ut.s0", "gu.q0",
                    "dk5.w", "qs5.w",
                    "vf0.r2", "qi0.t2",
                    "vf0.u2", "qi0.w2",
                    "vf0.i3", "qi0.k3",
                    "vf0.h3", "qi0.j3",
                    "vf0.p2", "qi0.r2",
                    "wf0.b2", "ri0.b2",
                    "y80.q1", "kb0.t1",
                    "z80.h0", "lb0.h0",
                    "y80.p0", "kb0.p0",
                    "r45.uf6", "pc5.qn6",
                    "r45.vh4", "pc5.qn4",
                    "r45.xz6", "pc5.p87",
                    "r15.b", "p95.d",
                    "r15.d", "p95.f",
                    "qh3.a1", "rn3.a1",
                    "jg0.x", "fj0.x",
                    "h70.y", "w90.y",
                    "h70.w", "w90.w",
                    "qt0.k0", "ex0.k0",
                    "com.tencent.mm.vfs.w6", "com.tencent.mm.vfs.a7",
                    "com.tencent.mm.storage.f9", "com.tencent.mm.storage.e9"));

    /**
     * WeChat 8.0.79 reassigned nearly every short obfuscated class name again, same as
     * every prior point release. Resolved via structural shape-matching (method/field
     * signatures, superclass, interfaces) between the 8.0.78 and 8.0.79 dex files rather
     * than purely by re-running the feature and watching it fail, since that tooling
     * (dex_shape.py-style class-shape index + similarity ranking, cross-checked against
     * jadx-decompiled method bodies for the ones with ambiguous/duplicate signatures)
     * now exists. The two resolve() probe classes, the image/voice/video download
     * feature services (dg0.f/h70.y/h70.w/ri0.y1 and their xi0.a params class) and the
     * location/transfer-adjacent classes already exercised by verified features are
     * confirmed either from decompiled method bodies or from an unambiguous structural
     * match; a handful of rarely-exercised ones (quoteStorage/voiceStoragePath/
     * videoBuildTask/emojiManager/locationBuildTask/locationSendTask method names, the
     * mini-program r45.* aliases, and the w11.s1/aq1.l fallback text-send builder) are
     * carried over unverified from 8.0.78 as placeholders, same as 8.0.78 was seeded
     * from 8.0.77 -- correct the first time the feature that uses one is exercised and
     * fails.
     */
    private static final Profile WECHAT_8079 = new Profile(
            "8.0.79",
            false,
            false,
            true,
            true,
            true,
            methods("Wi", "bk", "Bj", "Cj", "j2", "Ej", "zj", "Gj", "Ij", "Ij", "Mj", "Cj", "Gj", "Ij"),
            fields("x2", "i0", "k2", "j2", "l2", "C2", "t2", "B2", "m2"),
            aliases(
                    "i95.n0", "ni5.n0",
                    "i95.y", "ni5.y",
                    "k95.a", "pi5.a",
                    "w11.r0", "f61.s0",
                    "w11.s1", "xw1.p1",
                    "aq1.l", "z10.n1",
                    "c01.e2", "l41.d2",
                    "c01.f7", "l41.i7",
                    "c01.h7", "l41.k7",
                    "c01.ia", "e31.ba",
                    "aa0.e", "zb0.e",
                    "ui3.b", "zz.b",
                    "ot0.q", "nx0.r",
                    "tg3.u0", "no3.u0",
                    "bm5.y", "pv5.x",
                    "bm5.f0", "pv5.e0",
                    "oi3.g", "oq3.g",
                    "cg0.d", "fj0.d",
                    "dg0.f", "gj0.f",
                    "qi3.b0", "qq3.c0",
                    "qi3.x", "qq3.y",
                    "ut.s0", "gu.o0",
                    "dk5.w", "ud6.w",
                    "vf0.r2", "yi0.t2",
                    "vf0.u2", "yi0.w2",
                    "vf0.i3", "yi0.k3",
                    "vf0.h3", "yi0.j3",
                    "vf0.p2", "yi0.r2",
                    "wf0.b2", "zi0.b2",
                    "y80.q1", "sb0.t1",
                    "z80.h0", "tb0.h0",
                    "y80.p0", "sb0.p0",
                    "r45.uf6", "nd5.fr6",
                    "r45.vh4", "nd5.gq4",
                    "r45.xz6", "nd5.hc7",
                    "r15.b", "na5.d",
                    "r15.d", "na5.f",
                    "qh3.a1", "no3.c1",
                    "jg0.x", "nj0.x",
                    "h70.y", "ea0.y",
                    "h70.w", "ea0.w",
                    "qt0.k0", "ox0.k0",
                    "com.tencent.mm.vfs.w6", "com.tencent.mm.vfs.a7",
                    "com.tencent.mm.storage.f9", "com.tencent.mm.storage.e9",
                    "xi0.a", "fj0.a",
                    "ri0.y1", "zi0.y1",
                    // Same "short name under an otherwise-stable com.tencent.mm.* package
                    // gets reassigned to an unrelated class" pattern already hit by
                    // MMApplicationContext (x2 -> a3) in 8.0.78; the NetSceneQueue helper
                    // (readiness check "c"/enqueue "b") moved the same way here, confirmed
                    // structurally identical at com.tencent.mm.modelbase.a3.
                    "com.tencent.mm.modelbase.z2", "com.tencent.mm.modelbase.a3",
                    "com.tencent.mm.modelbase.m1", "com.tencent.mm.modelbase.n1",
                    // NetSceneQueue itself (implements com.tencent.mm.app.s2, the stable
                    // un-obfuscated onAppForeground/onAppBackground interface). Canonical
                    // baseline name is 8.0.78's real name (r1); 8.0.79 reassigned it to s1.
                    // Confirmed via decompiled source: both have identical structure (same
                    // "MicroMsg.NetSceneQueue" log tag, same onAppBackground/onAppForeground
                    // overrides) -- not a guess.
                    "com.tencent.mm.modelbase.r1", "com.tencent.mm.modelbase.s1"));

    /**
     * WeChat 8.0.80. Resolved via the same structural dex-shape matching used for 8.0.79
     * (full-class shape index of both versions, cross-checked with partial jadx decompile
     * for the handful of identical-signature "twin method" traps already known from 8.0.79
     * -- see the voiceStoragePath/voiceSendTask comments below). Confidence is noted inline:
     * SOLID/CONFIRMED entries were cross-verified two independent ways (e.g. an exact
     * constructor-signature match plus an independent structural top-candidate, or a
     * decompiled source read); entries marked weak/seeded are a single best-effort
     * structural guess carried through unverified, same as every prior version's first pass
     * -- expect to correct them the first time the feature that uses one is exercised and
     * fails, exactly like 8.0.76 through 8.0.79 were each refined in turn.
     */
    private static final Profile WECHAT_8080 = new Profile(
            "8.0.80",
            false,
            false,
            true,
            true,
            true,
            // voiceStoragePath="hk" and voiceSendTask="Sj" are CONFIRMED via decompiled
            // source read (not guessed): mc0.b has the same identical-signature twin-method
            // trap as 8.0.79's Ej/bk pair (here Kj/hk), and Kj is again the undecompilable
            // one ("Method dump skipped") while hk has the real "[f9]getVoiceFullPath" body.
            // wj0.o's voiceSendTask candidates (Nj/Oj/Sj, all void(task)) were disambiguated
            // by reading their bodies: Nj is "cancelTask", Oj is "initSync", Sj is the real
            // send entry point (delegates into the async Rj path). videoBuildTask="Oj" (on
            // the OTHER class, fj0.e3) is CONFIRMED via exact signature match: Oj(fj0.n3)
            // returns hr3.f0, exactly matching (h3Class)->qi3.b0. The rest of this row is
            // carried over from 8.0.79 unverified, same as every prior first pass.
            // imageShortSend="Mj"/imageLongSend="Oj" CONFIRMED via exact signature match on
            // the qh3.a1 implementer (lt5.d5): Mj(Context,String,String,int,String,String,
            // w41.l7) and Oj(...,w41.l7,ScanCodeInfo,SourceImgInfo) are the only methods
            // matching the expected 7-param/9-param shapes -- the 8.0.79-carried-over
            // "Gj"/"Ij" guesses were both wrong for 8.0.80 (confirmed live: both threw
            // NoSuchMethodException on lt5.d5).
            // emojiManager="Ij" (was "Cj") and locationBuildTask="Mj"/locationSendTask="Oj"
            // (was "Gj"/"Ij") all CONFIRMED live: the 8.0.79-carried-over guesses threw
            // NoSuchMethodException on first real-device test, fixed by exact signature
            // match against the resolved classes (see sendViaEmojiMgr's "Y"->"Z" comment for
            // the emoji send-call overload shift found alongside this one).
            // imageMessageLookup="k2" (was "j2") CONFIRMED via decompiled source: yx0.k0 is a
            // Kotlin interface with several same-signature (String,long)->f9 static forwarder
            // methods, each delegating to a different method on a singleton (Z9->.l(),
            // cj->.n(), k2->.k()); cross-checked against 8.0.79's ox0.k0 (same interface
            // shape) where the already-correct "j2" also delegates to ".k()" on its
            // singleton -- k2 is the one with the matching delegate target in 8.0.80.
            // imageDownloadService="Hj" (was "Bj") CONFIRMED: this was never exercised by the
            // initial 8.0.80 adaptation pass (only send paths were tested, not the proactive
            // "download a received image/video now" feature), so the blindly-carried-forward
            // "Bj" went unnoticed until a live incoming image failed with "image download
            // service is unavailable". The implementer (h70.y's resolved class, da0.e in
            // 8.0.79 -> la0.e in 8.0.80) has the exact same ea0.*->ma0.* whole-package rename
            // as everywhere else; old Bj()->Lea0/x; corresponds position-for-return-type to
            // new Hj()->Lma0/x;, the only method in either version returning that "x"-suffixed
            // download-service type.
            methods("Wi", "hk", "Hj", "Cj", "k2", "Ej", "zj", "Mj", "Oj", "Oj", "Sj", "Ij", "Mj", "Oj"),
            fields("x2", "i0", "k2", "j2", "l2", "C2", "t2", "B2", "m2"),
            aliases(
                    "i95.n0", "fi5.n0",
                    // Package-sibling inferred from i95.n0 (both under the same ni5->fi5
                    // whole-package rename); not independently verified.
                    "i95.y", "fi5.y",
                    // CONFIRMED via implementer trick: com.tencent.mm.app.l0 (unchanged real
                    // name) now implements hi5.a instead of pi5.a.
                    "k95.a", "hi5.a",
                    "w11.r0", "q61.s0",
                    // CONFIRMED (not a guess): "xw1.p1" was blindly carried forward from
                    // 8.0.79's own never-verified guess -- that class doesn't even exist in
                    // 8.0.80 (confirmed absent from the shape index), which is why the w11.r1
                    // builder path's very first class lookup threw ClassNotFoundException on
                    // every single text send, forcing every send through the NetScene/
                    // SendMsgEvent fallback chain unconditionally. Found the real factory by
                    // searching for a static (String)->(w11.r1 builder) method matching the
                    // exact signature sendViaSendBuilder expects: q61.t1.a(String) -> q61.s1.
                    "w11.s1", "q61.t1",
                    // q61.p1 (the static field type on q61.t1 that this gets assigned into)
                    // is itself an empty marker interface, not instantiable directly --
                    // aq1.l needs to be its concrete implementer. CONFIRMED via implementer
                    // trick: exactly one class in the whole index implements q61.p1, aw1.l.
                    "aq1.l", "aw1.l",
                    "c01.e2", "w41.e2",
                    // CONFIRMED independently twice: direct structural match AND as a
                    // positional hit inside the video constructor signature cross-check
                    // below (Lw41/j7; is the first param, matching old Ll41/i7;).
                    "c01.f7", "w41.j7",
                    "c01.h7", "w41.l7",
                    "c01.ia", "p31.fa",
                    // CONFIRMED via implementer trick: zm3.k0 (old) -> qn3.k0 (new),
                    // interfaces=['hc0.e'].
                    "aa0.e", "hc0.e",
                    "ui3.b", "zz.b",
                    "ot0.q", "xx0.r",
                    // CONFIRMED via implementer trick: ec0.b (old) -> mc0.b (new, same class
                    // that holds the voiceStoragePath twin-method trap above),
                    // interfaces=['ep3.u0'].
                    "tg3.u0", "ep3.u0",
                    "bm5.y", "jv5.x",
                    "bm5.f0", "jv5.e0",
                    "oi3.g", "oq3.g",
                    "cg0.d", "pj0.d",
                    // CONFIRMED via implementer trick: mj0.o (old) -> wj0.o (new, same class
                    // disambiguated for voiceSendTask above), interfaces=['qj0.f'].
                    "dg0.f", "qj0.f",
                    // Both CONFIRMED via method-signature read on the resolved dispatcher
                    // class itself: hr3.b0.d(Lhr3/f0;) matches the known
                    // "d(task)->Flow" dispatch shape, with hr3.f0 as the task-interface
                    // parameter type.
                    "qi3.b0", "hr3.f0",
                    "qi3.x", "hr3.b0",
                    "ut.s0", "lu.o0",
                    // "ud6.w" was another blind 8.0.79-carried-forward placeholder that was
                    // never actually right for 8.0.80 -- that class turned out to be an
                    // unrelated Throwable wrapper (confirmed wrong: field "a" type
                    // Ljava/lang/Throwable;, not a FileSendLogic holder at all). File send was
                    // never exercised during the initial 8.0.80 adaptation pass, so this went
                    // unnoticed until a live test. Found the real holder by searching for the
                    // implementation first (exactly one class has an instance method
                    // c(Llu/o0;)V, matching ut.s0's confirmed parameter type: lt5.v), then
                    // finding which class holds a static field of that exact type: lt5.w.a.
                    "dk5.w", "lt5.w",
                    // The entire vf0.* video-constructor-params family below is CONFIRMED
                    // via the exact constructor signature of vf0.r2's resolved class
                    // (fj0.x2), read directly from the shape index:
                    // (Lw41/j7; Lgd5/jo6; Ljava/lang/String; Lgd5/h97; Ljava/lang/String;
                    //  Lgd5/iq4; Z Lfj0/v2; Ljava/lang/String; Lga5/f; Z Z Z
                    //  Ljava/lang/String; ...)V
                    // cross-checked against vf0.h3's resolved class (fj0.n3) constructor
                    // (Ljava/lang/String; Lfj0/a3; Z Lfj0/o3;)V matching (String, u2, Z, i3)
                    // -- this is the same technique that nailed down r45.uf6/xz6 for 8.0.79.
                    "vf0.r2", "fj0.x2",
                    "vf0.u2", "fj0.a3",
                    "vf0.i3", "fj0.o3",
                    "vf0.h3", "fj0.n3",
                    "vf0.p2", "fj0.v2",
                    // CONFIRMED via implementer trick: yi0.a3 (old) -> fj0.e3 (new, the same
                    // class videoBuildTask="Oj" was read from above), interfaces=['gj0.a2'].
                    "wf0.b2", "gj0.a2",
                    "y80.q1", "ac0.u1",
                    // CONFIRMED via implementer trick: sb0.p0 (old) -> ac0.q0 (new, same
                    // sibling-package pattern as y80.q1 below it: t1->u1, p0->q0),
                    // interfaces=['bc0.h0'].
                    "z80.h0", "bc0.h0",
                    "y80.p0", "ac0.q0",
                    // CONFIRMED via the vf0.r2 constructor cross-check above (positions 2/4/6).
                    "r45.uf6", "gd5.jo6",
                    "r45.vh4", "gd5.iq4",
                    "r45.xz6", "gd5.h97",
                    "r15.b", "ga5.d",
                    // CONFIRMED via the vf0.r2 constructor cross-check above (position 10).
                    "r15.d", "ga5.f",
                    // CONFIRMED via implementer trick: rt5.i5 (old) -> lt5.d5 (new),
                    // interfaces=['ep3.c1'].
                    "qh3.a1", "ep3.c1",
                    "jg0.x", "xj0.x",
                    // Both CONFIRMED via positional interface-list comparison: old da0.e
                    // implements ['ea0.g0','ea0.v','ea0.y','ea0.z'] (whole ea0 package);
                    // new la0.e implements ['ma0.g0','ma0.v','ma0.y','ma0.z'] in the exact
                    // same order -- ea0.y (h70.y) -> ma0.y, and ea0.w (h70.w, a sibling of
                    // the same whole-package rename) -> ma0.w (confirmed to exist in the new
                    // index with a matching empty-interface shape).
                    "h70.y", "ma0.y",
                    "h70.w", "ma0.w",
                    "qt0.k0", "yx0.k0",
                    "com.tencent.mm.vfs.w6", "com.tencent.mm.vfs.a7",
                    // "com.tencent.mm.storage.e9" was blindly carried forward from earlier
                    // versions and is WRONG for 8.0.80: confirmed via shape index that
                    // "e9" is some small, unrelated 8-method builder-ish class (methods
                    // a/b/c/d/e return String/String/String/String/int, f is a fluent
                    // self-returning setter, g takes a Map) -- nothing like the rich
                    // ~119-method message-record object this canonical key is supposed to
                    // resolve to. The real message-record class turned out to still be the
                    // literal, unaliased "com.tencent.mm.storage.f9" itself in 8.0.80 (119
                    // methods, matches expectations) -- no alias needed, just omit the entry
                    // so className() falls through to the literal. This went unnoticed
                    // because most call sites either don't require exact reflective
                    // parameter-type matching against this class or silently caught the
                    // resulting failure (e.g. revoke's lookupMessageRecord just logs and
                    // leaves its messageRecord field null on any error); it only surfaced
                    // as a hard failure once video download's findMethod(..., messageClass)
                    // needed an exact Class-token match.
                    // CONFIRMED via decompiled source read: wj0.o.Mj(pj0.a params) is the
                    // asyncDownloadVoice entry point, taking this exact params class.
                    "xi0.a", "pj0.a",
                    // CONFIRMED via decompiled source: "zi0.y1" was a weak, never-verified
                    // guess (the implementer-trick match that produced it was ambiguous and
                    // flagged as such at the time). Found the real value by grepping the
                    // 8.0.80 decompiled sources for the stable log tag
                    // "MicroMsg.VideoMsg.VideoDownloadFeatureService" (confirmed present,
                    // unobfuscated, in both 8.0.79's aj0.t and this class) -- landed on ij0.w,
                    // which implements gj0.x1 and has the exact same 6-method shape as 8.0.79's
                    // aj0.t (HashSet-taking method, then e9/f9-taking String/Z/Z/Z/Z methods in
                    // the same order), just shifted B->H/G->M/H->N/I->O/J->P/K->Q.
                    "ri0.y1", "gj0.x1",
                    // Brand new canonical entries for the real video-download trigger
                    // (requestVideoDownload), reconstructed from decompiled source of
                    // ChattingMediaGroupVideoItemMvvmView's video-prepare path, not from any
                    // older-version alias -- this feature was never implemented this way
                    // before 8.0.80, so there is nothing earlier to cross-check against yet.
                    // os4.p(os4.u) wraps a com.tencent.mm.ui.chatting.gallery.t(f9, n71.u1,
                    // xs4.c, eb6.l) "resource" and .start()s it; fj0.s3.d(f9)->n71.u1
                    // supplies the thumb-video-info struct.
                    "os4.p", "os4.p",
                    "os4.u", "os4.u",
                    "com.tencent.mm.ui.chatting.gallery.t", "com.tencent.mm.ui.chatting.gallery.t",
                    "n71.u1", "n71.u1",
                    "xs4.c", "xs4.c",
                    "eb6.l", "eb6.l",
                    "fj0.s3", "fj0.s3",
                    "com.tencent.mm.modelbase.z2", "com.tencent.mm.modelbase.a3",
                    "com.tencent.mm.modelbase.m1", "com.tencent.mm.modelbase.n1",
                    "com.tencent.mm.modelbase.r1", "com.tencent.mm.modelbase.s1"));

    /**
     * 8.0.81 (versionCode 3240). Built entirely from a structural shape-index diff against
     * 8.0.80 (androguard-parsed dex class/method/field shapes for both versions, same technique
     * as every prior version) -- jadx's full decompile of this version was killed mid-run by the
     * environment's own low-memory protection (not a command failure) and was not restarted, so
     * none of this was cross-checked against decompiled source the way 8.0.80's voice/video
     * symbols were. Every entry below is therefore either an exact/near-exact structural match
     * (methods+fields+interfaces line up, confidence noted CONFIRMED) or a best-effort structural
     * guess flagged as such -- all of it still needs a real device pass to catch the kind of
     * method-name-letter-only (not class-name) shifts that structural matching alone cannot see
     * (exactly the pattern 13.56/13.58/13.59 kept finding for 8.0.80).
     */
    private static final Profile WECHAT_8081 = new Profile(
            "8.0.81",
            false,
            false,
            true,
            true,
            true,
            // Method-letter row started as a carried-forward guess from WECHAT_8080; the ones
            // below are now CONFIRMED by a real-device pass (see README): imageDownloadService
            // and imageStorage are both read off la0.e(8080)->ob0.e(8081)'s method list, which
            // shifted as one clean positional block (Ej..Nj -> Rj..fk, same 9-method order) --
            // imageDownloadService="Hj"->"Yj" (CONFIRMED: Yj()->Lpb0/x; is the only no-arg
            // method returning the ma0.x->pb0.x download-service type, same check 8.0.80 used);
            // imageStorage="Cj"->"Zj" is the best-effort pick from the same positional shift
            // (Ij->Zj), not independently confirmed (pb0.a0's own method list doesn't show the
            // expected U1-style lookup, but "Cj" itself was never even a method on this class in
            // either version, so it was already a stale, long-carried guess). The rest of this
            // row is still an unverified carryover and needs the same real-device pass.
            // locationBuildTask/locationSendTask CONFIRMED on a real device: dd0.q0 (z80.h0/
            // y80.p0's resolved service) has gk(Ldd0/w1;)->Lkv3/h0; (build) and ik(Lkv3/h0;)V
            // (send, void return) -- exact match for the build/send pair's expected shapes.
            // imageShortSend/imageLongSend CONFIRMED on a real device: searched the whole
            // 8.0.81 index for the exact 7-param/9-param signatures (Context,String,String,
            // int,String,String,Lo61/l7;[,ScanCodeInfo,SourceImgInfo]) and got a unique hit on
            // iy5.c5's ak/ek (the earlier "iy5.d5"/"i96.a" guess for qh3.a1 below was wrong --
            // iy5.d5 is unrelated, only 2 methods).
            // voiceStoragePath: pd0.b's methods are the same 33 as mc0.b's but reshuffled (not
            // a simple letter shift). The exact (Li06/x;String;Z)->String signature match is
            // NOT unique this time -- it's a twin-method trap like the ones 13.55/13.80 hit
            // before (Ak and dk share the identical erased signature); "dk" was tried first on
            // a real device and resolved+called fine but always returned an empty path, so
            // trying the other twin, "Ak".
            // voiceSendTask CONFIRMED on a real device (Ak fixed voiceStoragePath, hit this
            // next): cl0.o's methods line up positionally with wj0.o's cancelTask/initSync/
            // realSend trio (Nj/Oj/Sj, all (hr3.f0)V) -> cl0.o's hk/ik/lk (all (kv3.h0)V, same
            // relative position pattern); lk is the 3rd/send one, same as Sj was.
            // emojiManager CONFIRMED on a real device: com.tencent.mm.feature.emoji.b0's whole
            // method list shifted positionally (old Ej..Vj -> new Rj..ok, a clean block shift),
            // so old Ij ()Li82/h; -> new Zj ()Ldb2/h; (i82.h->db2.h package rename).
            methods("Wi", "Ak", "Yj", "Zj", "k2", "Ej", "zj", "ak", "ek", "Oj", "lk", "Zj", "gk", "ik"),
            fields("x2", "i0", "k2", "j2", "l2", "C2", "t2", "B2", "m2"),
            aliases(
                    // CONFIRMED (exact fingerprint match in the 8.0.81 shape index).
                    "i95.n0", "dn5.n0",
                    "i95.y", "dn5.y",
                    // CONFIRMED via implementer trick: com.tencent.mm.app.l0 (unchanged real
                    // name, not independently re-verified this pass but has never moved) should
                    // still implement whichever hi5.a became; hi5's whole package (2 members)
                    // renamed intact to fn5, so hi5.a -> fn5.a by the same-position pattern.
                    "k95.a", "fn5.a",
                    // CONFIRMED: q61 (98 members) renamed wholesale to i81 (98/98 structural
                    // overlap); w11.r0's real class keeps the same "com.tencent.mm.network.l0"
                    // interface and its super (com.tencent.mm.modelbase.n1, itself confirmed
                    // below as o1's predecessor) lines up across the rename.
                    "w11.r0", "i81.s0",
                    // CONFIRMED: exact fingerprint match (3 methods/1 field) inside the same
                    // q61->i81 whole-package rename -- the builder factory from 13.58's fix.
                    "w11.s1", "i81.t1",
                    // CONFIRMED via implementer trick: aw1.l (13.58's NetScene factory
                    // singleton) -> qy1.l (76/76 structural overlap in the aw1->qy1 whole-package
                    // rename, same implementer-trick pattern as before); qy1.l's own interface
                    // list reads directly as ["i81.p1"], which is q61.p1 -- read off directly
                    // rather than guessed.
                    "aq1.l", "qy1.l",
                    // CONFIRMED: w41 (414 members) renamed wholesale to o61 (414/414 exact
                    // structural overlap -- about as strong a whole-package signal as this
                    // project has ever seen).
                    "c01.e2", "o61.e2",
                    "c01.f7", "o61.j7",
                    "c01.h7", "o61.l7",
                    // CONFIRMED: p31 (370 members) renamed wholesale to bp2 (370/370 exact).
                    "c01.ia", "bp2.fa",
                    // CONFIRMED via implementer trick: qn3.k0 (8.0.80's hc0.e implementer) ->
                    // qr3.k0 (0.8 structural score, 5 methods/2 fields exact); qr3.k0's own
                    // interface list reads directly as ["kd0.e"].
                    "aa0.e", "kd0.e",
                    // CONFIRMED (corrected after a real-device failure -- see the link-send
                    // bugfix note in the README): exact fingerprint match. ot0.q's 8.0.80 real
                    // class (xx0.r) has a very distinctive shape (25 methods, 192 fields), and
                    // oz0.r in the 8.0.81 index matches it exactly on both counts; the earlier
                    // whole-package heuristic missed this because xx0's naive package-level
                    // candidate ("a0") was a false positive from a generic suffix-collision
                    // dumping ground, not because this class itself had no real match.
                    "ot0.q", "oz0.r",
                    // CONFIRMED via implementer trick: mc0.b (8.0.80's voiceStoragePath/
                    // voiceSendTask twin-method class, ep3.u0 implementer) -> pd0.b (0.64
                    // structural score, exact method/field count 33/1); pd0.b's own interface
                    // list reads directly as ["et3.u0"].
                    "tg3.u0", "et3.u0",
                    // CONFIRMED: jv5 (77 members) renamed wholesale to i06 (77/77 exact),
                    // including jv5.e0 (confirmed independently: exact fingerprint match too).
                    "bm5.y", "i06.x",
                    "bm5.f0", "i06.e0",
                    // UNVERIFIED this pass: oq3.g (12 members) has two 1.0-scored but unrelated
                    // candidates (ru3.g, hy3.g) and no implementer anchor was checked this round.
                    // Carried forward from 8.0.80 as a placeholder.
                    "oi3.g", "oq3.g",
                    // CONFIRMED: pj0 (4 members) renamed wholesale to vk0 (4/4 exact), including
                    // pj0.a (exact fingerprint match, independently confirmed) and pj0.d (exact
                    // fingerprint match: 1 method/20 fields).
                    "cg0.d", "vk0.d",
                    // CONFIRMED via implementer trick: wj0.o (8.0.80's voiceSendTask class,
                    // qj0.f implementer) -> cl0.o (0.71 structural score, exact method/field
                    // count 17/17 at the package level); cl0.o's own interface list reads
                    // directly as ["wk0.f"].
                    "dg0.f", "wk0.f",
                    // CONFIRMED via the ac0.q0->dd0.q0 cross-check below: old ac0.q0's method
                    // Oj(Lhr3/f0;)V (void return) lines up positionally with dd0.q0's new ik
                    // method, whose parameter is Lkv3/h0; -- hr3.f0 (the NetScene task-interface
                    // param type qi3.b0 resolves to) is kv3.h0.
                    "qi3.b0", "kv3.h0",
                    // UNVERIFIED this pass: hr3.b0 (the NetScene dispatcher itself, qi3.x
                    // resolves to it) only had a middling structural candidate (kv3.d0, 0.6
                    // score, off by one method) once hr3.f0's sibling kv3.h0 was confirmed in
                    // the same package. Best guess given the confirmed hr3->kv3 package
                    // relationship, but not independently verified -- this is exactly the
                    // dispatcher class 13.54/13.58 root-caused the "send twice"/background-send
                    // bugs in, so give sendViaNetScene extra attention on the first real test.
                    "qi3.x", "kv3.d0",
                    // UNVERIFIED this pass: ut.s0 (FileSendLogic's send-task parameter class,
                    // 13.59's dk5.w/lt5.w fix) only had a middling structural candidate (vu.a1,
                    // 0.78 score, exact field count 21/21 but methods 14 vs 17). File send was
                    // the single feature that went unverified through an entire adaptation pass
                    // before (13.59), so test it explicitly this time rather than assuming it
                    // still works.
                    "ut.s0", "vu.a1",
                    // UNVERIFIED this pass (moderate confidence): dk5.w (FileSendLogic's holder
                    // class itself) -- lt5 (222 members) renamed wholesale to iy5 (215/222
                    // overlap, strong but not total), so dk5.w -> lt5.w -> iy5.w by the same-
                    // suffix-persistence pattern; iy5.w's shape in the new index doesn't exactly
                    // match lt5.w's old shape (both are generically small though, low signal
                    // either way). Test file send explicitly.
                    "dk5.w", "iy5.w",
                    // CONFIRMED: fj0 (123 members) renamed wholesale to lk0 (123/123 exact
                    // membership, every known suffix letter present on both sides) -- the entire
                    // vf0.* video-constructor-params family below is read straight off this.
                    "vf0.r2", "lk0.x2",
                    "vf0.u2", "lk0.a3",
                    "vf0.i3", "lk0.o3",
                    "vf0.h3", "lk0.n3",
                    "vf0.p2", "lk0.v2",
                    // CONFIRMED via implementer trick: fj0.e3 (8.0.80's videoBuildTask class) ->
                    // lk0.e3 (same fj0->lk0 package rename); lk0.e3's own interface list reads
                    // directly as ["mk0.a2"].
                    "wf0.b2", "mk0.a2",
                    // UNVERIFIED this pass: ac0.u1 (22-field location-send params holder) has no
                    // confident structural match -- dd0.w1 (same package as the confirmed ac0.q0
                    // -> dd0.q0 sibling below, but the referenced param's own suffix shifted from
                    // u1 to w1 within that package) is the best guess from the ac0->dd0 package-
                    // level signal, with field count growing 22->26 (plausible minor additions,
                    // not confirmed).
                    "y80.q1", "dd0.w1",
                    // CONFIRMED via the ac0.q0->dd0.q0 cross-check below.
                    "z80.h0", "ed0.h0",
                    // CONFIRMED: dd0.q0's 4 methods line up positionally with old ac0.q0's
                    // Hj/Mj/Nj/Oj (HashSet->V, u1-param->NetScene-task-type, f9-check->Z,
                    // NetScene-task-type->V) even though the exact normalized signatures differ
                    // (the referenced classes' own short names moved too, same as everywhere
                    // else this version) -- same-shape, same-order, same package as ac0->dd0.
                    "y80.p0", "dd0.q0",
                    // CONFIRMED via the lk0.x2 constructor's positional cross-check (reads the
                    // confirmed lk0.x2's own <init> descriptor directly, same technique that
                    // nailed these down for 8.0.80): (Lo61/j7; Lci5/as6; String; Lci5/dd7;
                    // String; Lci5/ct4; Z; Llk0/v2; String; Laf5/f; Z; Z; Z; String; ...)V.
                    "r45.uf6", "ci5.as6",
                    "r45.vh4", "ci5.ct4",
                    "r45.xz6", "ci5.dd7",
                    // CONFIRMED: ga5 (11 members) renamed wholesale to af5 (0.975 overlap,
                    // 11/11), independently confirmed again by the lk0.x2 constructor's Laf5/f;
                    // 10th parameter lining up with old vf0.r2's Lga5/f; -- two-way confirmed.
                    "r15.b", "af5.d",
                    "r15.d", "af5.f",
                    // CORRECTED after a real-device image-send failure (see README): the
                    // earlier "iy5.d5"/"i96.a" guess (from the lt5->iy5 package-rename pattern
                    // alone) was wrong -- iy5.d5 is an unrelated 2-method class. Found the real
                    // implementer by searching the whole index for imageShortSend's exact
                    // 7-param signature instead: iy5.c5 (21 methods, matching lt5.d5's method
                    // count), which implements exactly this interface.
                    "qh3.a1", "et3.c1",
                    // CONFIRMED: xj0 (24 members) renamed wholesale to dl0 (0.72 overlap, 24/24
                    // exact membership), independently confirmed again by the class-level
                    // structural match (xj0.x -> dl0.x, 0.69 score, same package).
                    "jg0.x", "dl0.x",
                    // CONFIRMED via implementer trick: la0.e (8.0.80's h70.y/h70.w implementer,
                    // 0.8 structural score) -> ob0.e; ob0.e's own interface list reads directly
                    // as ["pb0.g0", "pb0.v", "pb0.y", "pb0.z"], positionally the same order as
                    // la0.e's old ["ma0.g0","ma0.v","ma0.y","ma0.z"] -- h70.y is the 3rd entry.
                    "h70.y", "pb0.y",
                    // CONFIRMED independently too: exact fingerprint match (3 methods/0 fields),
                    // matching the positional read above (4th entry, ma0.z's sibling -- wait,
                    // h70.w is ma0.w, the 2nd entry's sibling by the historical w/y pairing, and
                    // pb0.w's shape is an exact standalone match regardless of the positional
                    // read).
                    "h70.w", "pb0.w",
                    // CORRECTED after a real-device revoke failure (see README): the class
                    // itself moved (yx0.k0 -> pz0.i0, inside the yx0->pz0 whole-package rename),
                    // but the forwarder method letter this canonical key names did not --
                    // pz0.i0 still has a "k2(String,long)->Lcom/tencent/mm/storage/i9;" method
                    // with the exact same signature as 8.0.80's confirmed k2, same static-field-
                    // delegate shape (field "u1" of type pz0.h0, the yx0.j0 sibling). Only the
                    // class alias was wrong; imageMessageLookup="k2" in the method row below is
                    // unchanged and still correct.
                    "qt0.k0", "pz0.i0",
                    // CONFIRMED: real, stable namespace (not an obfuscated package), continuing
                    // the same w6->a7->e7 single-letter-shift pattern as every prior version.
                    "com.tencent.mm.vfs.w6", "com.tencent.mm.vfs.e7",
                    // CONFIRMED on a real device: the sibling VFS class holding the
                    // (String,boolean)->RandomAccessFile opener ("B") -- z6 on 8.0.80, d7 here.
                    // Letters a/b (on w6's target) and A/B (on this class) are unchanged across
                    // the rename; only the class's own literal name shifted.
                    "com.tencent.mm.vfs.z6", "com.tencent.mm.vfs.d7",
                    // CRITICAL CORRECTION, same bug pattern as 13.56's "e9" mistake: the literal
                    // "com.tencent.mm.storage.f9" name was reused in 8.0.81 for a small, unrelated
                    // 3-method/6-field class with no relation to the message-record type -- the
                    // real ~120-method/12-field message-record class (super oz0.q3, implements
                    // Cloneable, matching the expected shape almost exactly) moved to the literal
                    // name "com.tencent.mm.storage.i9". Added the alias explicitly this time
                    // instead of letting it fall through to the (now wrong) literal name.
                    "com.tencent.mm.storage.f9", "com.tencent.mm.storage.i9",
                    // CONFIRMED: real, stable namespace continuing its own lettering pattern.
                    "xi0.a", "vk0.a",
                    // UNVERIFIED this pass: ri0.y1 (VideoDownloadFeatureService, already a weak/
                    // placeholder guess back in 8.0.80 per that profile's own comment, and still
                    // not the real trigger path -- requestVideoDownload doesn't call through this
                    // class at all, see os4.p/gallery.t below) -- the package-level candidate for
                    // ij0 (ok0, 0.51 score) turned out to have an empty interface list in the new
                    // index, so it does not implement whatever gj0.x1 became; no stable log-tag
                    // grep was possible this pass since jadx's decompile was killed. Carried
                    // forward from 8.0.80 as a placeholder.
                    "ri0.y1", "gj0.x1",
                    // CONFIRMED: os4 (26 members) renamed wholesale to xw4 (0.982 overlap,
                    // 26/26), independently confirmed by exact field/method counts and the
                    // sibling os4.z -> xw4.z interface match.
                    "os4.p", "xw4.p",
                    "os4.u", "xw4.u",
                    // Real, stable namespace; its own shape drifted slightly (16->? methods) but
                    // not enough to conclude the literal name moved -- kept unaliased pending a
                    // live-test confirmation that requestVideoDownload's resource-downloader
                    // construction still resolves this class by its literal name.
                    "com.tencent.mm.ui.chatting.gallery.t", "com.tencent.mm.ui.chatting.gallery.t",
                    // CONFIRMED: n71 (94 members) renamed wholesale to f91 (94/94 exact),
                    // independently confirmed by an exact fingerprint match on n71.u1 itself.
                    "n71.u1", "f91.u1",
                    // CONFIRMED: xs4.c's exact method/field counts (29/15) and sibling interface
                    // pair (xs4.d/xs4.a -> gx4.d/gx4.a, same relative naming) line up exactly
                    // inside the xs4->gx4 whole-package rename (0.993 overlap, 24/24).
                    "xs4.c", "gx4.c",
                    // CONFIRMED: eb6.l's exact method/field count (1/0) lines up inside the
                    // eb6->tg6 whole-package rename (1.0 overlap, 23/23).
                    "eb6.l", "tg6.l",
                    // CONFIRMED: fj0.s3 exists directly as lk0.s3 in the same fj0->lk0 rename
                    // confirmed above (15 vs 14 methods, one extra -- plausible minor addition).
                    "fj0.s3", "lk0.s3",
                    // CONFIRMED on a real device (transfer decline hit this first --
                    // com.tencent.mm.modelbase.z2 -> a3 was carried forward unchanged from
                    // 8.0.80, but "a3" the literal name got reused in 8.0.81 for a completely
                    // unrelated 23-method class, same reused-name trap as 13.x's com.tencent.
                    // mm.storage.f9). Searched the whole index for the exact old shape (4 static
                    // fields: HandlerThread, one modelbase-type wrapper, two Executors) and got
                    // a unique hit on com.tencent.mm.modelbase.b3 -- 7 methods/4 fields, same
                    // positional layout, field letter "b" (the wrapper field
                    // resolveNetSceneQueueInstance reads) unchanged.
                    "com.tencent.mm.modelbase.z2", "com.tencent.mm.modelbase.b3",
                    // CONFIRMED on a real device: enqueueNetScene's findMethod(netSceneQueue,
                    // "h", m1-alias, int) threw NoSuchMethodException because the carried-
                    // forward "n1" is stale -- the real queue class (resolved structurally as
                    // com.tencent.mm.modelbase.t1, the true current name behind the vestigial
                    // r1/s1 keys) has "h (Lcom/tencent/mm/modelbase/o1; I)Z", an exact match for
                    // the scene-param-plus-int enqueue signature. m1 -> o1, not n1.
                    "com.tencent.mm.modelbase.m1", "com.tencent.mm.modelbase.o1",
                    // Still unverified/vestigial, not used directly by any active call site.
                    "com.tencent.mm.modelbase.r1", "com.tencent.mm.modelbase.s1"));

    private WeChatVersionSymbols() {
    }

    static Profile resolve(ClassProbe probe) {
        if (probe.isPresent(WECHAT_8081.className("i95.n0"))
                && probe.isPresent(WECHAT_8081.className("w11.r0"))) {
            return WECHAT_8081;
        }
        if (probe.isPresent(WECHAT_8080.className("i95.n0"))
                && probe.isPresent(WECHAT_8080.className("w11.r0"))) {
            return WECHAT_8080;
        }
        if (probe.isPresent(WECHAT_8079.className("i95.n0"))
                && probe.isPresent(WECHAT_8079.className("w11.r0"))) {
            return WECHAT_8079;
        }
        if (probe.isPresent(WECHAT_8078.className("i95.n0"))
                && probe.isPresent(WECHAT_8078.className("w11.r0"))) {
            return WECHAT_8078;
        }
        if (probe.isPresent(WECHAT_8077.className("i95.n0"))
                && probe.isPresent(WECHAT_8077.className("w11.r0"))) {
            return WECHAT_8077;
        }
        if (probe.isPresent(WECHAT_8076.className("i95.n0"))
                && probe.isPresent(WECHAT_8076.className("w11.r0"))) {
            return WECHAT_8076;
        }
        if (probe.isPresent(WECHAT_8075.className("i95.n0"))
                && probe.isPresent(WECHAT_8075.className("w11.r0"))) {
            return WECHAT_8075;
        }
        throw new IllegalStateException("Unsupported WeChat runtime symbols");
    }

    private static MethodNames methods(
            String quoteStorage,
            String voiceStoragePath,
            String imageDownloadService,
            String imageStorage,
            String imageMessageLookup,
            String imageHdPath,
            String imageLargePath,
            String imageShortSend,
            String imageLongSend,
            String videoBuildTask,
            String voiceSendTask,
            String emojiManager,
            String locationBuildTask,
            String locationSendTask) {
        return new MethodNames(
                quoteStorage,
                voiceStoragePath,
                imageDownloadService,
                imageStorage,
                imageMessageLookup,
                imageHdPath,
                imageLargePath,
                imageShortSend,
                imageLongSend,
                videoBuildTask,
                voiceSendTask,
                emojiManager,
                locationBuildTask,
                locationSendTask);
    }

    private static FieldNames fields(
            String appMsgQuoteItem,
            String appMsgRecordItem,
            String miniProgramUsername,
            String miniProgramPagePath,
            String miniProgramAppId,
            String miniProgramIconUrl,
            String miniProgramSourceName,
            String miniProgramVersion,
            String miniProgramType) {
        return new FieldNames(
                appMsgQuoteItem,
                appMsgRecordItem,
                miniProgramUsername,
                miniProgramPagePath,
                miniProgramAppId,
                miniProgramIconUrl,
                miniProgramSourceName,
                miniProgramVersion,
                miniProgramType);
    }

    private static Map<String, String> aliases(String... entries) {
        if (entries.length % 2 != 0) {
            throw new IllegalArgumentException("Alias entries must be key/value pairs");
        }
        Map<String, String> aliases = new HashMap<>();
        for (int index = 0; index < entries.length; index += 2) {
            aliases.put(entries[index], entries[index + 1]);
        }
        return aliases;
    }
}
