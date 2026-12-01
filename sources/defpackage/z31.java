package defpackage;

import android.graphics.SurfaceTexture;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.os.CancellationSignal;
import android.util.SparseBooleanArray;
import android.view.View;
import com.google.android.gms.auth.api.signin.internal.SignInHubActivity;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.PhotoViewer;
public final class z31 implements za6, kv7, zp6, pkc, g59 {
    public final byte a;
    public boolean b;
    public Object c;

    public z31(boolean z, boolean z2, boolean z3) {
        boolean z4;
        this.a = (byte) 8;
        if (!z && !z2 && !z3) {
            z4 = false;
        } else {
            z4 = true;
        }
        this.b = z4;
    }

    @Override
    public final void C0(Object obj) {
        this.b = true;
        Void r2 = (Void) obj;
        SignInHubActivity signInHubActivity = (SignInHubActivity) ((ru8) this.c).b;
        signInHubActivity.setResult(signInHubActivity.S, signInHubActivity.T);
        signInHubActivity.finish();
    }

    @Override
    public final void J(int i, int i2) {
        this.b = true;
        ((cc9) this.c).p(i, i2);
    }

    @Override
    public final boolean L(String str, MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.isFeatureRequired(str);
    }

    @Override
    public final int V() {
        MediaCodecInfo[] mediaCodecInfoArr = (MediaCodecInfo[]) this.c;
        if (mediaCodecInfoArr == null) {
            mediaCodecInfoArr = new MediaCodecList(this.b ? 1 : 0).getCodecInfos();
            this.c = mediaCodecInfoArr;
        }
        return mediaCodecInfoArr.length;
    }

    @Override
    public final void X(int i, int i2) {
        this.b = true;
        ((cc9) this.c).q(i, i2);
    }

    @Override
    public final void a(f59 f59Var, int i) {
        StringBuilder sb = (StringBuilder) this.c;
        if (this.b) {
            this.b = false;
        } else {
            sb.append(", ");
        }
        sb.append(i);
    }

    public final void b(int i) {
        y1f.p(!this.b);
        ((SparseBooleanArray) this.c).append(i, true);
    }

    public final void c(jm4 jm4Var) {
        for (int i = 0; i < jm4Var.a.size(); i++) {
            b(jm4Var.a(i));
        }
    }

    public final void d(int... iArr) {
        for (int i : iArr) {
            b(i);
        }
    }

    @Override
    public final MediaCodecInfo e(int i) {
        MediaCodecInfo[] mediaCodecInfoArr = (MediaCodecInfo[]) this.c;
        if (mediaCodecInfoArr == null) {
            mediaCodecInfoArr = new MediaCodecList(this.b ? 1 : 0).getCodecInfos();
            this.c = mediaCodecInfoArr;
        }
        return mediaCodecInfoArr[i];
    }

    public final jm4 f() {
        y1f.p(!this.b);
        this.b = true;
        return new jm4((SparseBooleanArray) this.c);
    }

    public final void g() {
        synchronized (this) {
            if (this.b) {
                return;
            }
            this.b = true;
            CancellationSignal cancellationSignal = (CancellationSignal) this.c;
            if (cancellationSignal != null) {
                try {
                    cancellationSignal.cancel();
                } catch (Throwable th) {
                    synchronized (this) {
                        notifyAll();
                        throw th;
                    }
                }
            }
            synchronized (this) {
                notifyAll();
            }
        }
    }

    @Override
    public final void g0(int i, int i2) {
        ((cc9) this.c).n(i, i2, null);
    }

    public final boolean h() {
        return this.b;
    }

    public final boolean i(int i, CharSequence charSequence) {
        if (charSequence != null && i >= 0 && charSequence.length() - i >= 0) {
            if (((tk2) this.c) == null) {
                return h();
            }
            boolean z = true;
            for (int i2 = 0; i2 < i && z; i2++) {
                byte directionality = Character.getDirectionality(charSequence.charAt(i2));
                z31 z31Var = jqb.a;
                if (directionality != 0) {
                    if (directionality != 1 && directionality != 2) {
                        switch (directionality) {
                            case 14:
                            case 15:
                                break;
                            case 16:
                            case 17:
                                break;
                            default:
                                z = true;
                                break;
                        }
                    }
                    z = false;
                }
                z = true;
            }
            if (!z) {
                return true;
            }
            if (z) {
                return false;
            }
            return h();
        }
        af8.d();
        return false;
    }

    public final void j() {
        this.b = false;
    }

    public final void k(char c) {
        kk1 kk1Var = (kk1) this.c;
        kk1Var.a(kk1Var.c, 1);
        char[] cArr = kk1Var.b;
        int i = kk1Var.c;
        kk1Var.c = i + 1;
        cArr[i] = c;
    }

    public final void l(String str) {
        int i;
        str.getClass();
        kk1 kk1Var = (kk1) this.c;
        kk1Var.a(kk1Var.c, str.length() + 2);
        char[] cArr = kk1Var.b;
        int i2 = kk1Var.c;
        int i3 = i2 + 1;
        cArr[i2] = '\"';
        int length = str.length();
        str.getChars(0, length, cArr, i3);
        int i4 = length + i3;
        int i5 = i3;
        while (i5 < i4) {
            char c = cArr[i5];
            byte[] bArr = dib.b;
            if (c < bArr.length && bArr[c] != 0) {
                int length2 = str.length();
                for (int i6 = i5 - i3; i6 < length2; i6++) {
                    kk1Var.a(i5, 2);
                    char charAt = str.charAt(i6);
                    byte[] bArr2 = dib.b;
                    if (charAt < bArr2.length) {
                        byte b = bArr2[charAt];
                        if (b == 0) {
                            i = i5 + 1;
                            kk1Var.b[i5] = charAt;
                        } else {
                            if (b == 1) {
                                String str2 = dib.a[charAt];
                                str2.getClass();
                                kk1Var.a(i5, str2.length());
                                str2.getChars(0, str2.length(), kk1Var.b, i5);
                                int length3 = str2.length() + i5;
                                kk1Var.c = length3;
                                i5 = length3;
                            } else {
                                char[] cArr2 = kk1Var.b;
                                cArr2[i5] = '\\';
                                cArr2[i5 + 1] = (char) b;
                                i5 += 2;
                                kk1Var.c = i5;
                            }
                        }
                    } else {
                        i = i5 + 1;
                        kk1Var.b[i5] = charAt;
                    }
                    i5 = i;
                }
                kk1Var.a(i5, 1);
                kk1Var.b[i5] = '\"';
                kk1Var.c = i5 + 1;
                return;
            }
            i5++;
        }
        cArr[i4] = '\"';
        kk1Var.c = i4 + 1;
    }

    public final void o(dze dzeVar) {
        if (this.b) {
            hrd.h("BillingLogger", "Skipping logging since initialization failed.");
            return;
        }
        try {
            ((mac) this.c).a(z90.a(dzeVar), new rmb((byte) 21));
        } catch (Throwable unused) {
            hrd.h("BillingLogger", "logging failed.");
        }
    }

    @Override
    public final void onError(rkc rkcVar, Exception exc) {
        View findViewWithTag;
        PhotoViewer photoViewer = (PhotoViewer) this.c;
        if (photoViewer.G2 == rkcVar) {
            zd4.g(exc, true);
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = photoViewer.p0.b;
            if (actionBarPopupWindow$ActionBarPopupWindowLayout != null && (findViewWithTag = actionBarPopupWindow$ActionBarPopupWindowLayout.findViewWithTag(10)) != null && findViewWithTag.getVisibility() == 0) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, photoViewer.w2, photoViewer.E);
                String M0 = ue6.M0(2131689472, "AppName");
                hd hdVar = alertDialog$Builder.a;
                hdVar.S = M0;
                hdVar.U = ue6.M0(2131752535, null);
                alertDialog$Builder.j(ue6.M0(2131747534, "Open"), new s38(this, (byte) 6));
                alertDialog$Builder.g(ue6.M0(2131752562, "Cancel"), null);
                photoViewer.b2(alertDialog$Builder);
            }
        }
    }

    @Override
    public final void onRenderedFirstFrame() {
        PhotoViewer photoViewer = (PhotoViewer) this.c;
        if (!photoViewer.H3) {
            photoViewer.H3 = true;
            photoViewer.f0.invalidate();
        }
        if (!photoViewer.E2) {
            photoViewer.D0();
            photoViewer.q(false);
        }
        if (photoViewer.F2 != null) {
            rkc rkcVar = photoViewer.G2;
            if (rkcVar == null || !rkcVar.X) {
                gl.e3(new og8(this, (byte) 1), 64L);
            }
        }
    }

    @Override
    public final void onStateChanged(boolean z, int i) {
        rkc rkcVar;
        int i2;
        vjc vjcVar;
        rkc rkcVar2;
        boolean z2;
        PhotoViewer photoViewer = (PhotoViewer) this.c;
        rkc rkcVar3 = photoViewer.G2;
        if (rkcVar3 != null) {
            if (!fo.w() && !photoViewer.r) {
                z2 = false;
            } else {
                z2 = true;
            }
            rkcVar3.s0(z2);
        }
        if (this.b && (rkcVar = photoViewer.G2) != null && rkcVar.U() != -9223372036854775807L) {
            this.b = false;
            if (photoViewer.X6.isEmpty() && photoViewer.d7.isEmpty() && photoViewer.Z6.isEmpty() && !photoViewer.g7.isEmpty() && (i2 = photoViewer.P4) >= 0 && i2 < photoViewer.g7.size()) {
                Object obj = photoViewer.g7.get(photoViewer.P4);
                if (obj instanceof rr6) {
                    rr6 rr6Var = (rr6) obj;
                    if (rr6Var.b && (vjcVar = rr6Var.s) != null) {
                        photoViewer.G2.o0(vjcVar.d * ((float) rkcVar2.U()));
                        yf8 yf8Var = photoViewer.Y7;
                        if (yf8Var != null) {
                            yf8Var.setProgress(rr6Var.s.d);
                        }
                    }
                }
            }
        }
        photoViewer.M2(i, z);
    }

    @Override
    public final boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture) {
        return false;
    }

    @Override
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        gl.d3(new og8(this, (byte) 0));
    }

    @Override
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
        float f2;
        PhotoViewer photoViewer = (PhotoViewer) this.c;
        if (photoViewer.z2 != null) {
            float f3 = i * f;
            int i4 = (int) f3;
            photoViewer.V = i4;
            float f4 = i2;
            photoViewer.W = (int) (f * f4);
            photoViewer.I0();
            qg8 qg8Var = photoViewer.z2;
            if (i2 == 0) {
                f2 = 1.0f;
            } else {
                f2 = f3 / f4;
            }
            qg8Var.a(f2, 0);
            if (photoViewer.C2 instanceof rjc) {
                ((rjc) photoViewer.C2).setHDRInfo(photoViewer.G2.V(null));
                rjc rjcVar = (rjc) photoViewer.C2;
                rjcVar.d = i4;
                rjcVar.e = i2;
                qh4 qh4Var = rjcVar.b;
                if (qh4Var != null) {
                    qh4Var.postRunnable(new mh4(qh4Var, i4, i2, (byte) 0));
                }
                if (photoViewer.d2 == 1) {
                    photoViewer.I1();
                }
            }
            photoViewer.I3 = true;
        }
    }

    @Override
    public final void r(int i, int i2) {
        this.b = true;
        ((cc9) this.c).j(i, i2);
    }

    public final String toString() {
        switch (this.a) {
            case 6:
                return ((ru8) this.c).toString();
            default:
                return super.toString();
        }
    }

    @Override
    public final boolean u0() {
        return true;
    }

    @Override
    public final boolean v(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.isFeatureSupported(str);
    }

    public z31(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
    }

    public z31(Object obj, byte b) {
        this.a = b;
        this.c = obj;
        this.b = true;
    }

    public final void m() {
    }

    public final void n() {
    }

    public z31() {
        this.a = (byte) 5;
        this.c = new SparseBooleanArray();
    }

    public z31(tk2 tk2Var, boolean z) {
        this((byte) 11, (Object) tk2Var, false);
        this.a = (byte) 11;
        this.b = z;
    }

    public z31(lm6 lm6Var, boolean z) {
        this.a = (byte) 7;
        this.c = lm6Var;
        this.b = z;
    }

    public z31(fed fedVar, ru8 ru8Var) {
        this.a = (byte) 6;
        this.b = false;
        this.c = ru8Var;
    }

    @Override
    public final void onSeekFinished(tj tjVar) {
    }

    @Override
    public final void onSeekStarted(tj tjVar) {
    }

    public z31(byte b) {
        this.a = b;
    }

    @Override
    public final void onRenderedFirstFrame(tj tjVar) {
        long j = tjVar.e;
        PhotoViewer photoViewer = (PhotoViewer) this.c;
        if (j == photoViewer.d8) {
            photoViewer.c8 = j;
            photoViewer.d8 = -1L;
            photoViewer.n();
        }
        if (photoViewer.F2 != null) {
            rkc rkcVar = photoViewer.G2;
            if (rkcVar == null || !rkcVar.X) {
                gl.e3(new og8(this, (byte) 2), 64L);
            }
        }
    }
}
