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
public final class w41 implements me6, jz7, nt6, tpc, r99 {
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
    public final void A2(Object obj) {
        this.b = true;
        Void r2 = (Void) obj;
        SignInHubActivity signInHubActivity = (SignInHubActivity) ((cjd) this.c).b;
        signInHubActivity.setResult(signInHubActivity.S, signInHubActivity.T);
        signInHubActivity.finish();
    }

    @Override
    public final boolean U() {
        return true;
    }

    @Override
    public final void a(q99 q99Var, int i) {
        StringBuilder sb = (StringBuilder) this.c;
        if (this.b) {
            this.b = false;
        } else {
            sb.append(", ");
        }
        sb.append(i);
    }

    public final void b(int i) {
        m7f.p(!this.b);
        ((SparseBooleanArray) this.c).append(i, true);
    }

    public final void c(io4 io4Var) {
        for (int i = 0; i < io4Var.a.size(); i++) {
            b(io4Var.a(i));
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
    public final void e2(int i, int i2) {
        ((jg9) this.c).n(i, i2, null);
    }

    public final io4 f() {
        m7f.p(!this.b);
        this.b = true;
        return new io4((SparseBooleanArray) this.c);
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

    @Override
    public final boolean i(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.isFeatureSupported(str);
    }

    public final boolean j(int i, CharSequence charSequence) {
        if (charSequence != null && i >= 0 && charSequence.length() - i >= 0) {
            if (((bm2) this.c) == null) {
                return h();
            }
            boolean z = true;
            for (int i2 = 0; i2 < i && z; i2++) {
                byte directionality = Character.getDirectionality(charSequence.charAt(i2));
                w41 w41Var = kvb.a;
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
        jd8.h();
        return false;
    }

    @Override
    public final boolean k(String str, MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.isFeatureRequired(str);
    }

    @Override
    public final int l() {
        MediaCodecInfo[] mediaCodecInfoArr = (MediaCodecInfo[]) this.c;
        if (mediaCodecInfoArr == null) {
            mediaCodecInfoArr = new MediaCodecList(this.b ? 1 : 0).getCodecInfos();
            this.c = mediaCodecInfoArr;
        }
        return mediaCodecInfoArr.length;
    }

    @Override
    public final void l1(int i, int i2) {
        this.b = true;
        ((jg9) this.c).q(i, i2);
    }

    public final void m() {
        this.b = false;
    }

    public final void n(char c) {
        il1 il1Var = (il1) this.c;
        il1Var.a(il1Var.c, 1);
        char[] cArr = il1Var.b;
        int i = il1Var.c;
        il1Var.c = i + 1;
        cArr[i] = c;
    }

    public final void o(String str) {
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
            byte[] bArr = enb.b;
            if (c < bArr.length && bArr[c] != 0) {
                int length2 = str.length();
                for (int i6 = i5 - i3; i6 < length2; i6++) {
                    il1Var.a(i5, 2);
                    char charAt = str.charAt(i6);
                    byte[] bArr2 = enb.b;
                    if (charAt < bArr2.length) {
                        byte b = bArr2[charAt];
                        if (b == 0) {
                            i = i5 + 1;
                            il1Var.b[i5] = charAt;
                        } else {
                            if (b == 1) {
                                String str2 = enb.a[charAt];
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
    public final void onError(vpc vpcVar, Exception exc) {
        View findViewWithTag;
        PhotoViewer photoViewer = (PhotoViewer) this.c;
        if (photoViewer.G2 == vpcVar) {
            cg4.g(exc, true);
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = photoViewer.p0.b;
            if (actionBarPopupWindow$ActionBarPopupWindowLayout != null && (findViewWithTag = actionBarPopupWindow$ActionBarPopupWindowLayout.findViewWithTag(10)) != null && findViewWithTag.getVisibility() == 0) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, photoViewer.w2, photoViewer.E);
                String M0 = ii6.M0(2131689472, "AppName");
                de deVar = alertDialog$Builder.a;
                deVar.S = M0;
                deVar.U = ii6.M0(2131752537, null);
                alertDialog$Builder.j(ii6.M0(2131747459, "Open"), new y78(this, (byte) 6));
                alertDialog$Builder.g(ii6.M0(2131752564, "Cancel"), null);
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
            vpc vpcVar = photoViewer.G2;
            if (vpcVar == null || !vpcVar.X) {
                bm.g3(new tk8(this, (byte) 1), 64L);
            }
        }
    }

    @Override
    public final void onStateChanged(boolean z, int i) {
        vpc vpcVar;
        int i2;
        zoc zocVar;
        vpc vpcVar2;
        boolean z2;
        PhotoViewer photoViewer = (PhotoViewer) this.c;
        vpc vpcVar3 = photoViewer.G2;
        if (vpcVar3 != null) {
            if (!gp.w() && !photoViewer.r) {
                z2 = false;
            } else {
                z2 = true;
            }
            vpcVar3.s0(z2);
        }
        if (this.b && (vpcVar = photoViewer.G2) != null && vpcVar.U() != -9223372036854775807L) {
            this.b = false;
            if (photoViewer.X6.isEmpty() && photoViewer.d7.isEmpty() && photoViewer.Z6.isEmpty() && !photoViewer.g7.isEmpty() && (i2 = photoViewer.P4) >= 0 && i2 < photoViewer.g7.size()) {
                Object obj = photoViewer.g7.get(photoViewer.P4);
                if (obj instanceof uu6) {
                    uu6 uu6Var = (uu6) obj;
                    if (uu6Var.b && (zocVar = uu6Var.s) != null) {
                        photoViewer.G2.o0(zocVar.d * ((float) vpcVar2.U()));
                        dk8 dk8Var = photoViewer.Z7;
                        if (dk8Var != null) {
                            dk8Var.setProgress(uu6Var.s.d);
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
        bm.f3(new tk8(this, (byte) 0));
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
            vk8 vk8Var = photoViewer.z2;
            if (i2 == 0) {
                f2 = 1.0f;
            } else {
                f2 = f3 / f4;
            }
            vk8Var.a(f2, 0);
            if (photoViewer.C2 instanceof voc) {
                ((voc) photoViewer.C2).setHDRInfo(photoViewer.G2.V(null));
                voc vocVar = (voc) photoViewer.C2;
                vocVar.d = i4;
                vocVar.e = i2;
                sj4 sj4Var = vocVar.b;
                if (sj4Var != null) {
                    sj4Var.postRunnable(new oj4(sj4Var, i4, i2, (byte) 0));
                }
                if (photoViewer.d2 == 1) {
                    photoViewer.I1();
                }
            }
            photoViewer.I3 = true;
        }
    }

    @Override
    public final void q0(int i, int i2) {
        this.b = true;
        ((jg9) this.c).p(i, i2);
    }

    public final void r(l4f l4fVar) {
        if (this.b) {
            qwd.h("BillingLogger", "Skipping logging since initialization failed.");
            return;
        }
        try {
            ((qfc) this.c).a(ya0.a(l4fVar), new pfc((byte) 0));
        } catch (Throwable unused) {
            qwd.h("BillingLogger", "logging failed.");
        }
    }

    public final String toString() {
        switch (this.a) {
            case 6:
                return ((cjd) this.c).toString();
            default:
                return super.toString();
        }
    }

    @Override
    public final void z(int i, int i2) {
        this.b = true;
        ((jg9) this.c).j(i, i2);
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

    public final void p() {
    }

    public final void q() {
    }

    public w41() {
        this.a = (byte) 5;
        this.c = new SparseBooleanArray();
    }

    public w41(bm2 bm2Var, boolean z) {
        this((byte) 11, (Object) bm2Var, false);
        this.a = (byte) 11;
        this.b = z;
    }

    public w41(zp6 zp6Var, boolean z) {
        this.a = (byte) 7;
        this.c = zp6Var;
        this.b = z;
    }

    public w41(pjd pjdVar, cjd cjdVar) {
        this.a = (byte) 6;
        this.b = false;
        this.c = cjdVar;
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
            photoViewer.n();
        }
        if (photoViewer.F2 != null) {
            vpc vpcVar = photoViewer.G2;
            if (vpcVar == null || !vpcVar.X) {
                bm.g3(new tk8(this, (byte) 2), 64L);
            }
        }
    }
}
