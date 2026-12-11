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
public final class w41 implements nd6, iy7, ps6, rnc, m89 {
    public final byte a;
    public boolean b;
    public Object c;

    public w41(boolean z, boolean z2, boolean z3) {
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
    public final void I(int i, int i2) {
        this.b = true;
        ((df9) this.c).p(i, i2);
    }

    @Override
    public final void J0(int i, int i2) {
        ((df9) this.c).n(i, i2, null);
    }

    @Override
    public final boolean K(String str, MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.isFeatureRequired(str);
    }

    @Override
    public final int U() {
        MediaCodecInfo[] mediaCodecInfoArr = (MediaCodecInfo[]) this.c;
        if (mediaCodecInfoArr == null) {
            mediaCodecInfoArr = new MediaCodecList(this.b ? 1 : 0).getCodecInfos();
            this.c = mediaCodecInfoArr;
        }
        return mediaCodecInfoArr.length;
    }

    @Override
    public final void W(Object obj) {
        this.b = true;
        Void r2 = (Void) obj;
        SignInHubActivity signInHubActivity = (SignInHubActivity) ((fu8) this.c).b;
        signInHubActivity.setResult(signInHubActivity.S, signInHubActivity.T);
        signInHubActivity.finish();
    }

    @Override
    public final void a(l89 l89Var, int i) {
        StringBuilder sb = (StringBuilder) this.c;
        if (this.b) {
            this.b = false;
        } else {
            sb.append(", ");
        }
        sb.append(i);
    }

    public final void b(int i) {
        g5f.p(!this.b);
        ((SparseBooleanArray) this.c).append(i, true);
    }

    public final void c(sn4 sn4Var) {
        for (int i = 0; i < sn4Var.a.size(); i++) {
            b(sn4Var.a(i));
        }
    }

    @Override
    public final MediaCodecInfo d(int i) {
        MediaCodecInfo[] mediaCodecInfoArr = (MediaCodecInfo[]) this.c;
        if (mediaCodecInfoArr == null) {
            mediaCodecInfoArr = new MediaCodecList(this.b ? 1 : 0).getCodecInfos();
            this.c = mediaCodecInfoArr;
        }
        return mediaCodecInfoArr[i];
    }

    public final void e(int... iArr) {
        for (int i : iArr) {
            b(i);
        }
    }

    @Override
    public final void e0(int i, int i2) {
        this.b = true;
        ((df9) this.c).q(i, i2);
    }

    public final sn4 f() {
        g5f.p(!this.b);
        this.b = true;
        return new sn4((SparseBooleanArray) this.c);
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

    public final boolean h() {
        return this.b;
    }

    public final boolean i(int i, CharSequence charSequence) {
        if (charSequence != null && i >= 0 && charSequence.length() - i >= 0) {
            if (((pl2) this.c) == null) {
                return h();
            }
            boolean z = true;
            for (int i2 = 0; i2 < i && z; i2++) {
                byte directionality = Character.getDirectionality(charSequence.charAt(i2));
                w41 w41Var = ntb.a;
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
        dc8.i();
        return false;
    }

    public final void j() {
        this.b = false;
    }

    public final void k(char c) {
        fl1 fl1Var = (fl1) this.c;
        fl1Var.a(fl1Var.c, 1);
        char[] cArr = fl1Var.b;
        int i = fl1Var.c;
        fl1Var.c = i + 1;
        cArr[i] = c;
    }

    public final void l(String str) {
        int i;
        str.getClass();
        fl1 fl1Var = (fl1) this.c;
        fl1Var.a(fl1Var.c, str.length() + 2);
        char[] cArr = fl1Var.b;
        int i2 = fl1Var.c;
        int i3 = i2 + 1;
        cArr[i2] = '\"';
        int length = str.length();
        str.getChars(0, length, cArr, i3);
        int i4 = length + i3;
        int i5 = i3;
        while (i5 < i4) {
            char c = cArr[i5];
            byte[] bArr = ilb.b;
            if (c < bArr.length && bArr[c] != 0) {
                int length2 = str.length();
                for (int i6 = i5 - i3; i6 < length2; i6++) {
                    fl1Var.a(i5, 2);
                    char charAt = str.charAt(i6);
                    byte[] bArr2 = ilb.b;
                    if (charAt < bArr2.length) {
                        byte b = bArr2[charAt];
                        if (b == 0) {
                            i = i5 + 1;
                            fl1Var.b[i5] = charAt;
                        } else {
                            if (b == 1) {
                                String str2 = ilb.a[charAt];
                                str2.getClass();
                                fl1Var.a(i5, str2.length());
                                str2.getChars(0, str2.length(), fl1Var.b, i5);
                                int length3 = str2.length() + i5;
                                fl1Var.c = length3;
                                i5 = length3;
                            } else {
                                char[] cArr2 = fl1Var.b;
                                cArr2[i5] = '\\';
                                cArr2[i5 + 1] = (char) b;
                                i5 += 2;
                                fl1Var.c = i5;
                            }
                        }
                    } else {
                        i = i5 + 1;
                        fl1Var.b[i5] = charAt;
                    }
                    i5 = i;
                }
                fl1Var.a(i5, 1);
                fl1Var.b[i5] = '\"';
                fl1Var.c = i5 + 1;
                return;
            }
            i5++;
        }
        cArr[i4] = '\"';
        fl1Var.c = i4 + 1;
    }

    @Override
    public final boolean l0() {
        return true;
    }

    public final void o(g2f g2fVar) {
        if (this.b) {
            nud.h("BillingLogger", "Skipping logging since initialization failed.");
            return;
        }
        try {
            ((ndc) this.c).a(xa0.a(g2fVar), new xpb((byte) 27));
        } catch (Throwable unused) {
            nud.h("BillingLogger", "logging failed.");
        }
    }

    @Override
    public final void onError(tnc tncVar, Exception exc) {
        View findViewWithTag;
        PhotoViewer photoViewer = (PhotoViewer) this.c;
        if (photoViewer.G2 == tncVar) {
            lf4.g(exc, true);
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = photoViewer.p0.b;
            if (actionBarPopupWindow$ActionBarPopupWindowLayout != null && (findViewWithTag = actionBarPopupWindow$ActionBarPopupWindowLayout.findViewWithTag(10)) != null && findViewWithTag.getVisibility() == 0) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, photoViewer.w2, photoViewer.E);
                String M0 = jh6.M0(2131689472, "AppName");
                ce ceVar = alertDialog$Builder.a;
                ceVar.S = M0;
                ceVar.U = jh6.M0(2131752537, null);
                alertDialog$Builder.j(jh6.M0(2131747475, "Open"), new e68(this, (byte) 7));
                alertDialog$Builder.g(jh6.M0(2131752564, "Cancel"), null);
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
            photoViewer.r(false);
        }
        if (photoViewer.F2 != null) {
            tnc tncVar = photoViewer.G2;
            if (tncVar == null || !tncVar.X) {
                am.g3(new pj8(this, (byte) 1), 64L);
            }
        }
    }

    @Override
    public final void onStateChanged(boolean z, int i) {
        tnc tncVar;
        int i2;
        wmc wmcVar;
        tnc tncVar2;
        boolean z2;
        PhotoViewer photoViewer = (PhotoViewer) this.c;
        tnc tncVar3 = photoViewer.G2;
        if (tncVar3 != null) {
            if (!fp.w() && !photoViewer.r) {
                z2 = false;
            } else {
                z2 = true;
            }
            tncVar3.s0(z2);
        }
        if (this.b && (tncVar = photoViewer.G2) != null && tncVar.U() != -9223372036854775807L) {
            this.b = false;
            if (photoViewer.X6.isEmpty() && photoViewer.d7.isEmpty() && photoViewer.Z6.isEmpty() && !photoViewer.g7.isEmpty() && (i2 = photoViewer.P4) >= 0 && i2 < photoViewer.g7.size()) {
                Object obj = photoViewer.g7.get(photoViewer.P4);
                if (obj instanceof vt6) {
                    vt6 vt6Var = (vt6) obj;
                    if (vt6Var.b && (wmcVar = vt6Var.s) != null) {
                        photoViewer.G2.o0(wmcVar.d * ((float) tncVar2.U()));
                        yi8 yi8Var = photoViewer.Z7;
                        if (yi8Var != null) {
                            yi8Var.setProgress(vt6Var.s.d);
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
        am.f3(new pj8(this, (byte) 0));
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
            rj8 rj8Var = photoViewer.z2;
            if (i2 == 0) {
                f2 = 1.0f;
            } else {
                f2 = f3 / f4;
            }
            rj8Var.a(f2, 0);
            if (photoViewer.C2 instanceof smc) {
                ((smc) photoViewer.C2).setHDRInfo(photoViewer.G2.V(null));
                smc smcVar = (smc) photoViewer.C2;
                smcVar.d = i4;
                smcVar.e = i2;
                cj4 cj4Var = smcVar.b;
                if (cj4Var != null) {
                    cj4Var.postRunnable(new zi4(cj4Var, i4, i2, (byte) 0));
                }
                if (photoViewer.d2 == 1) {
                    photoViewer.I1();
                }
            }
            photoViewer.I3 = true;
        }
    }

    @Override
    public final void p(int i, int i2) {
        this.b = true;
        ((df9) this.c).j(i, i2);
    }

    @Override
    public final boolean s(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.isFeatureSupported(str);
    }

    public final String toString() {
        switch (this.a) {
            case 6:
                return ((fu8) this.c).toString();
            default:
                return super.toString();
        }
    }

    public w41(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
    }

    public w41(Object obj, byte b) {
        this.a = b;
        this.c = obj;
        this.b = true;
    }

    public final void m() {
    }

    public final void n() {
    }

    public w41() {
        this.a = (byte) 5;
        this.c = new SparseBooleanArray();
    }

    public w41(pl2 pl2Var, boolean z) {
        this((byte) 11, (Object) pl2Var, false);
        this.a = (byte) 11;
        this.b = z;
    }

    public w41(bp6 bp6Var, boolean z) {
        this.a = (byte) 7;
        this.c = bp6Var;
        this.b = z;
    }

    public w41(khd khdVar, fu8 fu8Var) {
        this.a = (byte) 6;
        this.b = false;
        this.c = fu8Var;
    }

    @Override
    public final void onSeekFinished(nk nkVar) {
    }

    @Override
    public final void onSeekStarted(nk nkVar) {
    }

    public w41(byte b) {
        this.a = b;
    }

    @Override
    public final void onRenderedFirstFrame(nk nkVar) {
        long j = nkVar.e;
        PhotoViewer photoViewer = (PhotoViewer) this.c;
        if (j == photoViewer.e8) {
            photoViewer.d8 = j;
            photoViewer.e8 = -1L;
            photoViewer.n();
        }
        if (photoViewer.F2 != null) {
            tnc tncVar = photoViewer.G2;
            if (tncVar == null || !tncVar.X) {
                am.g3(new pj8(this, (byte) 2), 64L);
            }
        }
    }
}
