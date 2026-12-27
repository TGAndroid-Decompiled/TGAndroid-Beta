package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.opengl.GLException;
import android.util.Pair;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.io.File;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.WearAuthListenerService;
import org.telegram.messenger.a;
import org.telegram.messenger.video.VideoPlayerHolderBase;
import org.telegram.messenger.voip.NativeInstance;
import org.telegram.messenger.voip.VoIPDebugToSend;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.c;
import org.telegram.utils.twidget.x;
import org.webrtc.EglBase;
import org.webrtc.EglBase14;
import org.webrtc.Logging;
public final class yle implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public yle(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    private final void a() {
        x5f x5fVar = (x5f) this.b;
        WebView webView = (WebView) this.c;
        x76 x76Var = (x76) this.d;
        synchronized (x5fVar.a) {
            if (!x5fVar.u && x5fVar.o == webView && x5fVar.p == x76Var && !x5fVar.r) {
                if (x5fVar.s) {
                    mk4.d("WEB proxy: Base64 bridge installation timed out again; transport stopped");
                    x5fVar.q();
                    return;
                }
                x5fVar.s = true;
                mk4.d("WEB proxy: Base64 bridge installation timed out; retrying once");
                x5fVar.h();
            }
        }
    }

    @Override
    public final void run() {
        fo foVar;
        String absolutePath;
        Object obj;
        String absolutePath2;
        fo foVar2;
        int i;
        int i2;
        EGLContext eglCreateContext;
        Object obj2;
        int i3 = 0;
        switch (this.a) {
            case 0:
                ((VideoPlayerHolderBase) this.b).lambda$release$3((TLRPC.Document) this.c, (Runnable) this.d);
                return;
            case 1:
                cx4 cx4Var = (cx4) this.c;
                String str = ghe.a;
                td4 td4Var = ((nd4) ((dme) ((l8b) this.b).c)).a;
                td4Var.S = cx4Var;
                ff3 ff3Var = td4Var.s;
                nl U = ff3Var.U();
                ff3Var.V(U, 1017, new bf3(U, cx4Var, (xe3) this.d, (byte) 23));
                return;
            case 2:
                final ts8 ts8Var = (ts8) this.b;
                Uri uri = (Uri) this.c;
                vh7 vh7Var = (vh7) this.d;
                ts8Var.getClass();
                if ("tg".equals(uri.getScheme())) {
                    int intValue = Utilities.z(uri.getQueryParameter("account")).intValue();
                    Object obj3 = hk4.I(intValue).K.get(Utilities.z(uri.getQueryParameter("rid")));
                    TLRPC.TL_document tL_document = new TLRPC.TL_document();
                    tL_document.access_hash = Utilities.A(uri.getQueryParameter("hash")).longValue();
                    tL_document.id = Utilities.A(uri.getQueryParameter("id")).longValue();
                    tL_document.size = Utilities.A(uri.getQueryParameter("size")).longValue();
                    tL_document.dc_id = Utilities.z(uri.getQueryParameter("dc")).intValue();
                    tL_document.mime_type = uri.getQueryParameter("mime");
                    tL_document.file_reference = Utilities.v(uri.getQueryParameter("reference"));
                    TLRPC.TL_documentAttributeFilename tL_documentAttributeFilename = new TLRPC.TL_documentAttributeFilename();
                    tL_documentAttributeFilename.file_name = uri.getQueryParameter("name");
                    tL_document.attributes.add(tL_documentAttributeFilename);
                    tL_document.attributes.add(new TLRPC.TL_documentAttributeVideo());
                    if (hk4.I(intValue).V(hk4.t(null, tL_document))) {
                        File B = hk4.B(4);
                        StringBuilder sb = new StringBuilder();
                        sb.append(tL_document.dc_id);
                        sb.append("_");
                        absolutePath = new File(B, qz6.q(sb, tL_document.id, ".temp")).getAbsolutePath();
                    } else {
                        hk4.I(intValue);
                        absolutePath = hk4.M(tL_document, null, false, true).getAbsolutePath();
                    }
                    foVar = new fo(new File(absolutePath), true, tL_document.size, 1, tL_document, null, obj3, 0L, intValue, true);
                    ts8Var.b = foVar;
                } else {
                    foVar = new fo(new File(uri.getPath()), true, 0L, 0, null, null, null, 0L, 0, true, 0, 0, null, 0, true);
                    ts8Var.b = foVar;
                }
                ts8Var.c = foVar.d[4];
                float f = ts8Var.h;
                if (f != 0.0f) {
                    ts8Var.e(vh7Var, f, ts8Var.r);
                    ts8Var.h = 0.0f;
                }
                an.h3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b = r2;
                        ts8 ts8Var2 = ts8Var;
                        switch (b) {
                            case 0:
                                ts8Var2.a = true;
                                ts8Var2.e = null;
                                if (ts8Var2.b != null) {
                                    ts8Var2.s = true;
                                    PhotoViewer photoViewer = ts8Var2.Q.a;
                                    Drawable[] drawableArr = PhotoViewer.i9;
                                    if (photoViewer.x3) {
                                        photoViewer.m2(true);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            default:
                                ts8Var2.a = true;
                                ts8Var2.e = null;
                                if (ts8Var2.b != null) {
                                    ts8Var2.s = true;
                                    PhotoViewer photoViewer2 = ts8Var2.Q.a;
                                    Drawable[] drawableArr2 = PhotoViewer.i9;
                                    if (photoViewer2.x3) {
                                        photoViewer2.m2(true);
                                        return;
                                    }
                                    return;
                                }
                                return;
                        }
                    }
                });
                return;
            case 3:
                final ts8 ts8Var2 = (ts8) this.b;
                qle qleVar = (qle) this.c;
                vh7 vh7Var2 = (vh7) this.d;
                ts8Var2.getClass();
                if (qleVar.b()) {
                    foVar2 = new fo(new File(qleVar.d.getPath()), true, 0L, 0, null, null, null, 0L, 0, true, 0, 0, null, 0, true);
                    ts8Var2.b = foVar2;
                } else {
                    int i4 = mfe.w0;
                    try {
                        i4 = Utilities.z(qleVar.d.getQueryParameter("account")).intValue();
                    } catch (Exception e) {
                        mk4.g(e, true);
                    }
                    int i5 = i4;
                    try {
                        obj = hk4.I(i5).K.get(Utilities.z(qleVar.d.getQueryParameter("rid")));
                    } catch (Exception e2) {
                        mk4.g(e2, true);
                        obj = null;
                    }
                    TLRPC.Document document = qleVar.g;
                    if (hk4.I(i5).V(hk4.t(null, document))) {
                        File B2 = hk4.B(4);
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(document.dc_id);
                        sb2.append("_");
                        absolutePath2 = new File(B2, qz6.q(sb2, document.id, ".temp")).getAbsolutePath();
                    } else {
                        hk4.I(i5);
                        absolutePath2 = hk4.M(document, null, false, true).getAbsolutePath();
                    }
                    foVar2 = new fo(new File(absolutePath2), true, document.size, 1, document, null, obj, 0L, i5, true);
                    ts8Var2.b = foVar2;
                }
                ts8Var2.c = foVar2.d[4];
                float f2 = ts8Var2.h;
                if (f2 != 0.0f) {
                    ts8Var2.e(vh7Var2, f2, ts8Var2.r);
                    ts8Var2.h = 0.0f;
                }
                an.h3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b = r2;
                        ts8 ts8Var22 = ts8Var2;
                        switch (b) {
                            case 0:
                                ts8Var22.a = true;
                                ts8Var22.e = null;
                                if (ts8Var22.b != null) {
                                    ts8Var22.s = true;
                                    PhotoViewer photoViewer = ts8Var22.Q.a;
                                    Drawable[] drawableArr = PhotoViewer.i9;
                                    if (photoViewer.x3) {
                                        photoViewer.m2(true);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            default:
                                ts8Var22.a = true;
                                ts8Var22.e = null;
                                if (ts8Var22.b != null) {
                                    ts8Var22.s = true;
                                    PhotoViewer photoViewer2 = ts8Var22.Q.a;
                                    Drawable[] drawableArr2 = PhotoViewer.i9;
                                    if (photoViewer2.x3) {
                                        photoViewer2.m2(true);
                                        return;
                                    }
                                    return;
                                }
                                return;
                        }
                    }
                });
                return;
            case 4:
                rpe rpeVar = (rpe) this.b;
                TLObject tLObject = (TLObject) this.c;
                rid ridVar = (rid) this.d;
                g8e g8eVar = rpeVar.f;
                int i6 = rpeVar.b;
                rpe.g = System.currentTimeMillis();
                if (tLObject != null) {
                    bqc bqcVar = (bqc) tLObject;
                    i = 0;
                    kq7.w1(i6).q4(bqcVar.users, false);
                    if (!rpeVar.d(ridVar.id, bqcVar)) {
                        rpeVar.d = 0;
                        rpeVar.e = false;
                        return;
                    }
                    e38.f(i6).k(334, new Object[0]);
                } else {
                    i = 0;
                }
                rpeVar.d = i;
                if (rpeVar.e) {
                    an.r(g8eVar);
                    an.i3(g8eVar, 10000L);
                    return;
                }
                return;
            case 5:
                VoIPDebugToSend.a((VoIPDebugToSend) this.b, (File) this.c, (pgd) this.d);
                return;
            case 6:
                qqd qqdVar = (qqd) this.b;
                EglBase.Context context = (EglBase.Context) this.c;
                int[] iArr = (int[]) this.d;
                StringBuilder sb3 = new StringBuilder("VoIPEglBase.create context, shared: ");
                sb3.append(context != null);
                qqdVar.c(sb3.toString());
                if (context != null && !(context instanceof EglBase14.Context)) {
                    po6.j("Only an EGL 1.4 context can be shared");
                    return;
                }
                EGLContext rawContext = context == null ? null : ((EglBase14.Context) context).getRawContext();
                ?? obj4 = new Object();
                EGLSurface eGLSurface = EGL14.EGL_NO_SURFACE;
                obj4.d = eGLSurface;
                obj4.e = eGLSurface;
                EGLDisplay eglGetDisplay = EGL14.eglGetDisplay(0);
                if (eglGetDisplay != EGL14.EGL_NO_DISPLAY) {
                    int[] iArr2 = new int[2];
                    if (EGL14.eglInitialize(eglGetDisplay, iArr2, 0, iArr2, 1)) {
                        obj4.c = eglGetDisplay;
                        EGLConfig[] eGLConfigArr = new EGLConfig[1];
                        int[] iArr3 = new int[1];
                        if (EGL14.eglChooseConfig(eglGetDisplay, iArr, 0, eGLConfigArr, 0, 1, iArr3, 0)) {
                            if (iArr3[0] > 0) {
                                EGLConfig eGLConfig = eGLConfigArr[0];
                                if (eGLConfig != null) {
                                    obj4.b = eGLConfig;
                                    int i7 = 0;
                                    while (true) {
                                        if (i7 < iArr.length - 1) {
                                            if (iArr[i7] == 12352) {
                                                int i8 = iArr[i7 + 1];
                                                if (i8 == 4) {
                                                    i2 = 2;
                                                } else if (i8 == 64) {
                                                    i2 = 3;
                                                }
                                            } else {
                                                i7++;
                                            }
                                        }
                                    }
                                    i2 = 1;
                                    Logging.d("VoIPEglBase", "Using OpenGL ES version " + i2);
                                    EGLDisplay eGLDisplay = obj4.c;
                                    EGLConfig eGLConfig2 = obj4.b;
                                    if (rawContext != null && rawContext == EGL14.EGL_NO_CONTEXT) {
                                        ar4.i("Invalid sharedContext");
                                        return;
                                    }
                                    int[] iArr4 = {12440, i2, 12344};
                                    if (rawContext == null) {
                                        rawContext = EGL14.EGL_NO_CONTEXT;
                                    }
                                    synchronized (EglBase.lock) {
                                        eglCreateContext = EGL14.eglCreateContext(eGLDisplay, eGLConfig2, rawContext, iArr4, 0);
                                    }
                                    if (eglCreateContext != EGL14.EGL_NO_CONTEXT) {
                                        obj4.a = eglCreateContext;
                                        qqdVar.r = obj4;
                                        return;
                                    }
                                    throw new GLException(EGL14.eglGetError(), "Failed to create EGL context: 0x" + Integer.toHexString(EGL14.eglGetError()));
                                }
                                ar4.i("eglChooseConfig returned null");
                                return;
                            }
                            ar4.i("Unable to find any matching EGL config");
                            return;
                        }
                        throw new GLException(EGL14.eglGetError(), "eglChooseConfig failed: 0x" + Integer.toHexString(EGL14.eglGetError()));
                    }
                    throw new GLException(EGL14.eglGetError(), "Unable to initialize EGL14: 0x" + Integer.toHexString(EGL14.eglGetError()));
                }
                throw new GLException(EGL14.eglGetError(), "Unable to get EGL14 display: 0x" + Integer.toHexString(EGL14.eglGetError()));
            case 7:
                ((VoIPService) this.b).lambda$startConferenceGroupCall$56((TLRPC.TL_error) this.c, (String) this.d);
                return;
            case 8:
                ((VoIPService) this.b).lambda$onBroadcastStateChanged$17((wg2) this.c, (NativeInstance) this.d);
                return;
            case 9:
                ((ose) this.b).run();
                ((y66) this.c).N((y66) this.d);
                return;
            case 10:
                lhe lheVar = (lhe) this.b;
                lz7[] lz7VarArr = (lz7[]) this.c;
                TL_wallet.walletTransactionPeerUser wallettransactionpeeruser = (TL_wallet.walletTransactionPeerUser) this.d;
                if (lheVar == null) {
                    lz7 lz7Var = lz7VarArr[0];
                    if (lz7Var != null) {
                        lz7Var.dismiss();
                    }
                    e T = LaunchActivity.T();
                    if (T != null) {
                        T.presentFragment(rx1.ra(wallettransactionpeeruser.user_id));
                        return;
                    }
                    return;
                }
                return;
            case 11:
                lz7[] lz7VarArr2 = (lz7[]) this.b;
                lz7VarArr2[0].setOnDismissListener(new bh((TLRPC.User) this.c, (TL_wallet.walletTransactionPeerUser) this.d, (byte) 18));
                lz7VarArr2[0].dismiss();
                return;
            case 12:
                lhe lheVar2 = (lhe) this.b;
                lz7[] lz7VarArr3 = (lz7[]) this.c;
                TL_wallet.WalletTransactionPeer walletTransactionPeer = (TL_wallet.WalletTransactionPeer) this.d;
                if (lheVar2 == null) {
                    lz7 lz7Var2 = lz7VarArr3[0];
                    if (lz7Var2 != null) {
                        lz7Var2.dismiss();
                    }
                    e T2 = LaunchActivity.T();
                    if (T2 != null) {
                        T2.presentFragment(rx1.ra(-walletTransactionPeer.channel_id));
                        return;
                    }
                    return;
                }
                return;
            case 13:
                ((jhe) this.b).a(((String[]) this.c)[0], Boolean.valueOf(((boolean[]) this.d)[0]));
                return;
            case 14:
                vxe vxeVar = (vxe) this.b;
                rxe rxeVar = (rxe) this.c;
                vxeVar.b = rxeVar;
                rxeVar.m(vxeVar.c);
                vxeVar.k0 = Float.NaN;
                vxeVar.b(vxeVar.g0, vxeVar.j0);
                vxeVar.e.setVisibility(0);
                ((sxe) this.d).run();
                cd9 cd9Var = vxeVar.d;
                if (cd9Var != null) {
                    vxeVar.d = null;
                    cd9Var.run();
                    return;
                }
                return;
            case 15:
                ((WalletEngine2) this.b).lambda$previewSignMessage$11((vg5) this.c, (qhe) this.d);
                return;
            case 16:
                ((jhe) this.b).a((Long) this.c, (String) this.d);
                return;
            case 17:
                ((jhe) this.b).a((String) this.c, (String) this.d);
                return;
            case 18:
                ((WalletEngine2) this.b).lambda$previewTonConnect$2((vg5) this.c, (jhe) this.d);
                return;
            case 19:
                tze tzeVar = (tze) this.b;
                int[] iArr5 = (int[]) this.c;
                Bitmap bitmap = (Bitmap) this.d;
                tzeVar.C = false;
                uze uzeVar = tzeVar.d0;
                boolean z = uzeVar.e1;
                cye cyeVar = uzeVar.c;
                if (z) {
                    return;
                }
                if (tzeVar.u == null) {
                    tzeVar.u = Bitmap.createBitmap(288, 288, Bitmap.Config.ARGB_8888);
                    if (cyeVar.isShown() && cyeVar.getAlpha() > 0.0f) {
                        sze szeVar = tzeVar.r;
                        szeVar.a(0.0f);
                        szeVar.b = 1.0f;
                    }
                }
                tzeVar.u.setPixels(iArr5, 0, 288, 0, 0, 288, 288);
                if (bitmap != null && tzeVar.w == null) {
                    tzeVar.w = bitmap;
                }
                if (tzeVar.D) {
                    tzeVar.c();
                }
                uzeVar.h0();
                return;
            case 20:
                f0f f0fVar = (f0f) this.b;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, f0fVar.getResourceProvider(), f0fVar.getParentActivity());
                alertDialog$Builder.a.V = qo6.M0(2131742574, null);
                alertDialog$Builder.a.X = qo6.M0(2131742577, null);
                alertDialog$Builder.g(qo6.M0(2131752532, null), null);
                alertDialog$Builder.j(qo6.M0(2131742579, null), new fl8(f0fVar, (c) this.c, (oe5) this.d, (byte) 23));
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
                return;
            case 21:
                q2f q2fVar = (q2f) this.c;
                an.h3(new p2f((r2f) this.b, q2fVar, t2f.e(q2fVar.a, new rrb((File) this.d, (byte) 5))));
                return;
            case 22:
                String str2 = (String) this.b;
                String str3 = (String) this.c;
                byte[] bArr = (byte[]) this.d;
                int i9 = WearAuthListenerService.r;
                str2.getClass();
                if (!str2.equals("/tg-wear-auth/offer")) {
                    if (!str2.equals("/tg-wear-auth/cancel")) {
                        mk4.b("wear-auth: unexpected path ".concat(str2));
                        return;
                    }
                    mk4.b("wear-auth: cancel from " + str3);
                    BigInteger bigInteger = s3f.a;
                    mk4.b("wear-auth: cancel received; dropping session and dismissing sheet");
                    s3f.d = null;
                    d01 d01Var = s3f.c;
                    if (d01Var != null) {
                        d01Var.dismiss();
                        s3f.c = null;
                        return;
                    }
                    return;
                }
                StringBuilder p = g19.p("wear-auth: offer from ", str3, " (");
                p.append(bArr.length);
                p.append(" bytes)");
                mk4.b(p.toString());
                BigInteger bigInteger2 = s3f.a;
                if (bArr.length != 272) {
                    mk4.b("wear-auth: malformed offer (" + bArr.length + ")");
                    return;
                }
                byte[] copyOfRange = Arrays.copyOfRange(bArr, 0, 16);
                byte[] copyOfRange2 = Arrays.copyOfRange(bArr, 16, bArr.length);
                jq2 jq2Var = s3f.d;
                if (jq2Var != null && Arrays.equals((byte[]) jq2Var.b, copyOfRange)) {
                    mk4.b("wear-auth: duplicate offer (same sessionId) — ignoring");
                    return;
                }
                mk4.b("wear-auth: new session " + s3f.c(copyOfRange) + " from " + str3);
                s3f.d = new jq2(copyOfRange, copyOfRange2, str3);
                Context context2 = LaunchActivity.N1;
                if (context2 == null) {
                    context2 = a.b;
                }
                if (context2 != null) {
                    e T3 = LaunchActivity.T();
                    krd resourceProvider = T3 != null ? T3.getResourceProvider() : null;
                    d01 d01Var2 = s3f.c;
                    if (d01Var2 != null) {
                        d01Var2.dismiss();
                        s3f.c = null;
                    }
                    d01 h = de9.h(1, resourceProvider, context2, false);
                    FrameLayout frameLayout = new FrameLayout(context2);
                    h.Q = frameLayout;
                    int i10 = mfe.w0;
                    ArrayList arrayList = new ArrayList();
                    arrayList.clear();
                    for (int i11 = 0; i11 < 4; i11++) {
                        if (mfe.h(i11).o()) {
                            if (!ConnectionsManager.getInstance(i11).isTestBackend()) {
                                i10 = i11;
                            }
                            arrayList.add(Integer.valueOf(i11));
                        }
                    }
                    Collections.sort(arrayList, new rfa((byte) 26));
                    if (arrayList.isEmpty()) {
                        return;
                    }
                    FrameLayout frameLayout2 = new FrameLayout(context2);
                    FrameLayout frameLayout3 = new FrameLayout(context2);
                    int M = an.M(14.0f);
                    int i12 = ord.c5;
                    Drawable Z = ord.Z(M, ord.u0(i12, resourceProvider));
                    msd M2 = qsd.M(i12);
                    frameLayout3.setBackground(Z);
                    qsd.j(frameLayout3, Z, M2, null, resourceProvider);
                    vg0 vg0Var = new vg0(context2);
                    vg0Var.setRoundRadius(an.M(14.0f));
                    vg0Var.getImageReceiver().E0 = true;
                    je0 je0Var = new je0((krd) null);
                    int[] iArr6 = {mfe.w0};
                    TLRPC.User f3 = mfe.h(iArr6[0]).f();
                    je0Var.q(f3);
                    vg0Var.g(f3, je0Var);
                    frameLayout3.addView(vg0Var, tzg.e(28, 28, 115));
                    ImageView imageView = new ImageView(context2);
                    imageView.setScaleType(ImageView.ScaleType.CENTER);
                    qsd.s(imageView, ord.l5, resourceProvider, PorterDuff.Mode.SRC_IN);
                    imageView.setImageResource(2131230877);
                    frameLayout3.addView(imageView, tzg.d(18, 18.0f, 21, 0.0f, 0.0f, 4.0f, 0.0f));
                    frameLayout2.addView(frameLayout3, tzg.e(52, 28, 17));
                    frameLayout2.setPadding(an.M(8.0f), an.M(4.0f), an.M(8.0f), 0);
                    frameLayout.addView(frameLayout2, tzg.q(-2, -2, 0.0f, 51, 6, 4, 6, 0));
                    m6h.a(frameLayout2);
                    if (arrayList.size() <= 1) {
                        frameLayout2.setVisibility(8);
                    }
                    LinearLayout j = de9.j(context2, 1);
                    frameLayout.addView(j, tzg.e(-1, -1, 119));
                    vg0 vg0Var2 = new vg0(context2);
                    j.addView(vg0Var2, tzg.s(130, 130, 49, 32.0f, 32.0f, 32.0f, 9.66f));
                    q57.e0(i10).g2(vg0Var2, "Utya3D", "😎", "130_130");
                    int i13 = ord.d5;
                    TextView b = c9h.b(context2, 20.0f, i13, true, resourceProvider);
                    de9.p(b, 17, null, 2131742290);
                    j.addView(b, tzg.s(-1, -2, 49, 32.0f, 24.0f, 32.0f, 9.66f));
                    TextView b2 = c9h.b(context2, 14.0f, i13, false, null);
                    de9.p(b2, 17, null, 2131742291);
                    j.addView(b2, tzg.t(-1, -2, 49, 32, 0, 32, 24));
                    z71 g = ayb.g(24, resourceProvider, context2, true);
                    g.setText(qo6.M0(2131747819, null));
                    j.addView(g, tzg.t(-1, 48, 7, 12, 12, 12, 8));
                    int i14 = ord.U6;
                    h.q0(i14);
                    h.G(i14);
                    frameLayout2.setOnClickListener(new rh(h, frameLayout3, arrayList, iArr6, je0Var, vg0Var, (byte) 5));
                    g.setOnClickListener(new tld(g, iArr6, (byte) 25));
                    s3f.c = h;
                    h.show();
                    return;
                }
                return;
            case 23:
                z4f z4fVar = (z4f) this.b;
                y4f y4fVar = (y4f) this.c;
                Bitmap bitmap2 = (Bitmap) this.d;
                z4fVar.getClass();
                if (z4f.f != null) {
                    boolean z2 = (y4fVar.d <= 0 || y4fVar.e <= 0) && bitmap2 != null;
                    if (bitmap2 != null) {
                        z4fVar.d.put(y4fVar.b, bitmap2);
                        if (z2) {
                            int i15 = y4fVar.d;
                            int i16 = y4fVar.e;
                            if (i15 == 0) {
                                if (i16 == 0) {
                                    y4fVar.d = bitmap2.getWidth();
                                    y4fVar.e = bitmap2.getHeight();
                                } else {
                                    y4fVar.d = (int) ((bitmap2.getWidth() / bitmap2.getHeight()) * y4fVar.e);
                                }
                            } else if (i16 == 0) {
                                y4fVar.e = (int) ((bitmap2.getHeight() / bitmap2.getWidth()) * y4fVar.d);
                            }
                        }
                    }
                    ArrayList arrayList2 = (ArrayList) z4f.f.remove(y4fVar.b);
                    if (arrayList2 != null) {
                        int size = arrayList2.size();
                        while (i3 < size) {
                            Object obj5 = arrayList2.get(i3);
                            i3++;
                            Pair pair = (Pair) obj5;
                            ((ImageReceiver) pair.first).e0(bitmap2);
                            if (z2 && (obj2 = pair.second) != null) {
                                ((Runnable) obj2).run();
                            }
                        }
                        return;
                    }
                    return;
                }
                return;
            case 24:
                a();
                return;
            default:
                ((x) this.b).q((y7f) this.c, (String) this.d);
                return;
        }
    }
}
