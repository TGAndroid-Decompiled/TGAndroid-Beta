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
public final class w41 implements od6, vy7, qs6, boc, v89 {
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
    public final void B(Object obj) {
        this.b = true;
        Void r2 = (Void) obj;
        SignInHubActivity signInHubActivity = (SignInHubActivity) ((n19) this.c).b;
        signInHubActivity.setResult(signInHubActivity.S, signInHubActivity.T);
        signInHubActivity.finish();
    }

    @Override
    public final void F(int i, int i2) {
        this.b = true;
        ((mf9) this.c).q(i, i2);
    }

    @Override
    public final boolean K(String str, MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.isFeatureRequired(str);
    }

    @Override
    public final void S(int i, int i2) {
        ((mf9) this.c).n(i, i2, null);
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
    public final void a(u89 u89Var, int i) {
        StringBuilder sb = (StringBuilder) this.c;
        if (this.b) {
            this.b = false;
        } else {
            sb.append(", ");
        }
        sb.append(i);
    }

    public final void b(int i) {
        p5f.p(!this.b);
        ((SparseBooleanArray) this.c).append(i, true);
    }

    @Override
    public final void c(int i, int i2) {
        this.b = true;
        ((mf9) this.c).j(i, i2);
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

    public final void e(tn4 tn4Var) {
        for (int i = 0; i < tn4Var.a.size(); i++) {
            b(tn4Var.a(i));
        }
    }

    public final void f(int... iArr) {
        for (int i : iArr) {
            b(i);
        }
    }

    public final tn4 g() {
        p5f.p(!this.b);
        this.b = true;
        return new tn4((SparseBooleanArray) this.c);
    }

    public final void h() {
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

    public final boolean i() {
        return this.b;
    }

    @Override
    public final boolean i0() {
        return true;
    }

    public final boolean j(int i, CharSequence charSequence) {
        if (charSequence != null && i >= 0 && charSequence.length() - i >= 0) {
            if (((pl2) this.c) == null) {
                return i();
            }
            boolean z = true;
            for (int i2 = 0; i2 < i && z; i2++) {
                byte directionality = Character.getDirectionality(charSequence.charAt(i2));
                w41 w41Var = stb.a;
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
            return i();
        }
        mc8.i();
        return false;
    }

    public final void k() {
        this.b = false;
    }

    public final void l(char c) {
        il1 il1Var = (il1) this.c;
        il1Var.a(il1Var.c, 1);
        char[] cArr = il1Var.b;
        int i = il1Var.c;
        il1Var.c = i + 1;
        cArr[i] = c;
    }

    public final void m(String str) {
        int i;
        str.getClass();
        il1 il1Var = (il1) this.c;
        il1Var.a(il1Var.c, str.length() + 2);
        char[] cArr = il1Var.b;
        int i2 = il1Var.c;
        int i3 = i2 + 1;
        cArr[i2] = '\"';
        int length = str.length();
        str.getChars(0, length, cArr, i3);
        int i4 = length + i3;
        int i5 = i3;
        while (i5 < i4) {
            char c = cArr[i5];
            byte[] bArr = nlb.b;
            if (c < bArr.length && bArr[c] != 0) {
                int length2 = str.length();
                for (int i6 = i5 - i3; i6 < length2; i6++) {
                    il1Var.a(i5, 2);
                    char charAt = str.charAt(i6);
                    byte[] bArr2 = nlb.b;
                    if (charAt < bArr2.length) {
                        byte b = bArr2[charAt];
                        if (b == 0) {
                            i = i5 + 1;
                            il1Var.b[i5] = charAt;
                        } else {
                            if (b == 1) {
                                String str2 = nlb.a[charAt];
                                str2.getClass();
                                il1Var.a(i5, str2.length());
                                str2.getChars(0, str2.length(), il1Var.b, i5);
                                int length3 = str2.length() + i5;
                                il1Var.c = length3;
                                i5 = length3;
                            } else {
                                char[] cArr2 = il1Var.b;
                                cArr2[i5] = '\\';
                                cArr2[i5 + 1] = (char) b;
                                i5 += 2;
                                il1Var.c = i5;
                            }
                        }
                    } else {
                        i = i5 + 1;
                        il1Var.b[i5] = charAt;
                    }
                    i5 = i;
                }
                il1Var.a(i5, 1);
                il1Var.b[i5] = '\"';
                il1Var.c = i5 + 1;
                return;
            }
            i5++;
        }
        cArr[i4] = '\"';
        il1Var.c = i4 + 1;
    }

    @Override
    public final void onError(doc docVar, Exception exc) {
        View findViewWithTag;
        PhotoViewer photoViewer = (PhotoViewer) this.c;
        if (photoViewer.G2 == docVar) {
            mf4.g(exc, true);
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = photoViewer.p0.b;
            if (actionBarPopupWindow$ActionBarPopupWindowLayout != null && (findViewWithTag = actionBarPopupWindow$ActionBarPopupWindowLayout.findViewWithTag(10)) != null && findViewWithTag.getVisibility() == 0) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, photoViewer.w2, photoViewer.E);
                String M0 = kh6.M0(2131689472, "AppName");
                de deVar = alertDialog$Builder.a;
                deVar.S = M0;
                deVar.U = kh6.M0(2131752536, null);
                alertDialog$Builder.j(kh6.M0(2131747483, "Open"), new p68(this, (byte) 7));
                alertDialog$Builder.g(kh6.M0(2131752563, "Cancel"), null);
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
            doc docVar = photoViewer.G2;
            if (docVar == null || !docVar.X) {
                bm.g3(new yj8(this, (byte) 1), 64L);
            }
        }
    }

    @Override
    public final void onStateChanged(boolean z, int i) {
        doc docVar;
        int i2;
        gnc gncVar;
        doc docVar2;
        boolean z2;
        PhotoViewer photoViewer = (PhotoViewer) this.c;
        doc docVar3 = photoViewer.G2;
        if (docVar3 != null) {
            if (!fp.w() && !photoViewer.r) {
                z2 = false;
            } else {
                z2 = true;
            }
            docVar3.s0(z2);
        }
        if (this.b && (docVar = photoViewer.G2) != null && docVar.U() != -9223372036854775807L) {
            this.b = false;
            if (photoViewer.X6.isEmpty() && photoViewer.d7.isEmpty() && photoViewer.Z6.isEmpty() && !photoViewer.g7.isEmpty() && (i2 = photoViewer.P4) >= 0 && i2 < photoViewer.g7.size()) {
                Object obj = photoViewer.g7.get(photoViewer.P4);
                if (obj instanceof hu6) {
                    hu6 hu6Var = (hu6) obj;
                    if (hu6Var.b && (gncVar = hu6Var.s) != null) {
                        photoViewer.G2.o0(gncVar.d * ((float) docVar2.U()));
                        hj8 hj8Var = photoViewer.Z7;
                        if (hj8Var != null) {
                            hj8Var.setProgress(hu6Var.s.d);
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
        bm.f3(new yj8(this, (byte) 0));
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
            ak8 ak8Var = photoViewer.z2;
            if (i2 == 0) {
                f2 = 1.0f;
            } else {
                f2 = f3 / f4;
            }
            ak8Var.a(f2, 0);
            if (photoViewer.C2 instanceof cnc) {
                ((cnc) photoViewer.C2).setHDRInfo(photoViewer.G2.V(null));
                cnc cncVar = (cnc) photoViewer.C2;
                cncVar.d = i4;
                cncVar.e = i2;
                dj4 dj4Var = cncVar.b;
                if (dj4Var != null) {
                    dj4Var.postRunnable(new aj4(dj4Var, i4, i2, (byte) 0));
                }
                if (photoViewer.d2 == 1) {
                    photoViewer.I1();
                }
            }
            photoViewer.I3 = true;
        }
    }

    public final void p(p2f p2fVar) {
        if (this.b) {
            tud.h("BillingLogger", "Skipping logging since initialization failed.");
            return;
        }
        try {
            ((tdc) this.c).a(xa0.a(p2fVar), new bqb((byte) 26));
        } catch (Throwable unused) {
            tud.h("BillingLogger", "logging failed.");
        }
    }

    @Override
    public final void q(int i, int i2) {
        this.b = true;
        ((mf9) this.c).p(i, i2);
    }

    @Override
    public final boolean s(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.isFeatureSupported(str);
    }

    public final String toString() {
        switch (this.a) {
            case 6:
                return ((n19) this.c).toString();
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

    public final void n() {
    }

    public final void o() {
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

    public w41(cp6 cp6Var, boolean z) {
        this.a = (byte) 7;
        this.c = cp6Var;
        this.b = z;
    }

    public w41(shd shdVar, n19 n19Var) {
        this.a = (byte) 6;
        this.b = false;
        this.c = n19Var;
    }

    @Override
    public final void onSeekFinished(ok okVar) {
    }

    @Override
    public final void onSeekStarted(ok okVar) {
    }

    public w41(byte b) {
        this.a = b;
    }

    @Override
    public final void onRenderedFirstFrame(ok okVar) {
        long j = okVar.e;
        PhotoViewer photoViewer = (PhotoViewer) this.c;
        if (j == photoViewer.e8) {
            photoViewer.d8 = j;
            photoViewer.e8 = -1L;
            photoViewer.o();
        }
        if (photoViewer.F2 != null) {
            doc docVar = photoViewer.G2;
            if (docVar == null || !docVar.X) {
                bm.g3(new yj8(this, (byte) 2), 64L);
            }
        }
    }
}
