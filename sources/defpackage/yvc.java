package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Point;
import android.graphics.Shader;
import android.net.Uri;
import android.opengl.GLES20;
import android.os.Looper;
import android.text.TextUtils;
import android.view.TextureView;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import java.io.File;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.CountDownLatch;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.video.VideoAds;
import org.telegram.messenger.voip.VideoCapturerDevice;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_update;
import org.webrtc.EglBase;
import org.webrtc.VideoFileRenderer;
import org.webrtc.VideoFrame;
import org.webrtc.VideoSource;
public final class yvc implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public yvc(String str, String str2) {
        this.a = (byte) 1;
        this.b = str;
        this.c = str2;
    }

    @Override
    public final void run() {
        int i;
        float[] fArr;
        ArrayList arrayList = null;
        switch (this.a) {
            case 0:
                ((ef) this.c).dismiss();
                y50.w(uo6.a0(null, null, 2131750406, (String) this.b), fwc.k(), 2131623990, 36);
                return;
            case 1:
                y50.w(uo6.a0(null, null, 2131750422, (String) this.b, (String) this.c), fwc.k(), 2131623990, 36);
                return;
            case 2:
                bl6 bl6Var = (bl6) this.b;
                if (((dta) this.c).a instanceof h2) {
                    bl6Var.cancel(false);
                    return;
                }
                return;
            case 3:
                ((VideoAds) this.c).lambda$showPremium$19((a19) this.b);
                return;
            case 4:
                ((VideoAds) this.c).lambda$load$0((TLObject) this.b);
                return;
            case 5:
                ((VideoAds) this.c).lambda$show$16((cxc) this.b);
                return;
            case 6:
                eq5.V0((Context) this.c, null, (za3) this.b, null);
                return;
            case 7:
                VideoCapturerDevice.lambda$checkScreenCapturerSize$1((VideoCapturerDevice) this.c, (Point) this.b);
                return;
            case 8:
                VideoFileRenderer.a((VideoFileRenderer) this.c, (VideoFrame) this.b);
                return;
            case 9:
                VideoFileRenderer.c((VideoFileRenderer) this.c, (CountDownLatch) this.b);
                return;
            case 10:
                ozc ozcVar = (ozc) this.c;
                nzc nzcVar = (nzc) this.b;
                ozcVar.getClass();
                try {
                    nzcVar.run();
                    return;
                } catch (Exception e) {
                    ozcVar.b(e);
                    return;
                }
            case 11:
                a1d a1dVar = (a1d) this.c;
                hd4 hd4Var = (hd4) this.b;
                Throwable cause = hd4Var.getCause();
                if ((cause instanceof yz6) && (cause.toString().contains("av1") || cause.toString().contains("av01"))) {
                    rk4.g(hd4Var, true);
                    rk4.d("av1 codec failed, we think this codec is not supported");
                    cq7.g1().edit().putBoolean("unsupport_video/av01", true).commit();
                    HashMap hashMap = a1d.u0;
                    if (hashMap != null) {
                        hashMap.clear();
                    }
                    ArrayList arrayList2 = a1dVar.S;
                    if (arrayList2 != null) {
                        int i2 = 0;
                        while (i2 < arrayList2.size()) {
                            x0d x0dVar = (x0d) arrayList2.get(i2);
                            int i3 = 0;
                            while (true) {
                                ArrayList arrayList3 = x0dVar.d;
                                if (i3 < arrayList3.size()) {
                                    z0d z0dVar = (z0d) arrayList3.get(i3);
                                    if (!TextUtils.isEmpty(z0dVar.m) && !a1d.D0(z0dVar.m)) {
                                        arrayList3.remove(i3);
                                        i3--;
                                    }
                                    i3++;
                                } else {
                                    if (arrayList3.isEmpty()) {
                                        arrayList2.remove(i2);
                                        i2--;
                                    }
                                    i2++;
                                }
                            }
                        }
                        arrayList = arrayList2;
                    }
                    a1dVar.S = arrayList;
                    if (arrayList != null) {
                        a1dVar.j0(arrayList, a1dVar.T);
                        return;
                    }
                    return;
                }
                TextureView textureView = a1dVar.n;
                if (textureView != null && ((!a1dVar.I && (cause instanceof a07)) || (cause instanceof zyb))) {
                    a1dVar.I = true;
                    if (a1dVar.d != null) {
                        ViewGroup viewGroup = (ViewGroup) textureView.getParent();
                        if (viewGroup != null) {
                            int indexOfChild = viewGroup.indexOfChild(a1dVar.n);
                            viewGroup.removeView(a1dVar.n);
                            viewGroup.addView(a1dVar.n, indexOfChild);
                        }
                        ov3 ov3Var = a1dVar.b;
                        if (ov3Var != null) {
                            ov3Var.postRunnable(new ulc(a1dVar, (byte) 20));
                            return;
                        }
                        a1dVar.d.T0(a1dVar.n);
                        a1dVar.d.v1(a1dVar.n);
                        ArrayList arrayList4 = a1dVar.S;
                        if (arrayList4 != null) {
                            a1dVar.j0(arrayList4, a1dVar.T);
                        } else {
                            boolean z = a1dVar.a0;
                            Uri uri = a1dVar.W;
                            String str = a1dVar.Y;
                            if (z) {
                                a1dVar.k0(uri, str, a1dVar.X, a1dVar.Z);
                            } else {
                                a1dVar.i0(uri, str);
                            }
                        }
                        a1dVar.g0();
                        return;
                    }
                    return;
                }
                a1dVar.N.onError(a1dVar, hd4Var);
                return;
            case 12:
                ((a1d) ((w2a) this.c).f).O.M(true, (float[]) this.b);
                return;
            case 13:
                c1d c1dVar = (c1d) this.c;
                if (c1dVar.b == ((rqb) this.b) && c1dVar.d) {
                    c1dVar.j();
                    return;
                }
                return;
            case 14:
                String str2 = swc.a;
                ((sd4) ((m1d) ((t7b) this.c).c)).a.G.X((ep2) this.b);
                return;
            case 15:
                a2d a2dVar = (a2d) this.b;
                String str3 = swc.a;
                yd4 yd4Var = ((sd4) ((m1d) ((t7b) this.c).c)).a;
                yd4Var.k0 = a2dVar;
                yd4Var.m.e(25, new jf3(a2dVar));
                return;
            case 16:
                String str4 = swc.a;
                lf3 lf3Var = ((sd4) ((m1d) ((t7b) this.c).c)).a.s;
                pl U = lf3Var.U();
                lf3Var.V(U, 1030, new es2(U, (Exception) this.b, (byte) 22));
                return;
            case 17:
                String str5 = swc.a;
                lf3 lf3Var2 = ((sd4) ((m1d) ((t7b) this.c).c)).a.s;
                pl U2 = lf3Var2.U();
                lf3Var2.V(U2, 1019, new es2(U2, (String) this.b, (byte) 29));
                return;
            case 18:
                r1d r1dVar = (r1d) this.c;
                mk4.I(r1dVar.H);
                cn.g3(new yvc(r1dVar, mk4.L((TLRPC.Document) this.b), (byte) 19));
                return;
            case 19:
                r1d r1dVar2 = (r1d) this.c;
                r1dVar2.r = (File) this.b;
                r1dVar2.b();
                return;
            case 20:
                v1d v1dVar = (v1d) this.c;
                Bitmap bitmap = (Bitmap) this.b;
                if (bitmap != null) {
                    if (v1dVar.x != null) {
                        Bitmap bitmap2 = v1dVar.w;
                        if (bitmap2 != null) {
                            bitmap2.recycle();
                        }
                        v1dVar.w = v1dVar.x;
                    }
                    v1dVar.x = bitmap;
                    Bitmap bitmap3 = v1dVar.x;
                    Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                    BitmapShader bitmapShader = new BitmapShader(bitmap3, tileMode, tileMode);
                    v1dVar.K = bitmapShader;
                    bitmapShader.setLocalMatrix(v1dVar.P);
                    v1dVar.N.setShader(v1dVar.K);
                    v1dVar.invalidate();
                    int M = cn.M(150.0f);
                    float width = bitmap.getWidth() / bitmap.getHeight();
                    if (width > 1.0f) {
                        i = (int) (M / width);
                    } else {
                        M = (int) (M * width);
                        i = M;
                    }
                    ViewGroup.LayoutParams layoutParams = v1dVar.getLayoutParams();
                    if (v1dVar.getVisibility() != 0 || layoutParams.width != M || layoutParams.height != i) {
                        layoutParams.width = M;
                        layoutParams.height = i;
                        v1dVar.setVisibility(0);
                        v1dVar.requestLayout();
                    }
                }
                v1dVar.f = null;
                return;
            case 21:
                ((VideoSource) this.c).lambda$setVideoProcessor$2((VideoFrame) this.b);
                return;
            case 22:
                k5d k5dVar = (k5d) this.c;
                CountDownLatch countDownLatch = (CountDownLatch) this.b;
                k5dVar.getClass();
                synchronized (EglBase.lock) {
                    GLES20.glUseProgram(0);
                }
                j6d j6dVar = k5dVar.w;
                if (j6dVar != null) {
                    j6dVar.d();
                    k5dVar.w = null;
                }
                l8d l8dVar = k5dVar.s;
                k8d k8dVar = l8dVar.d;
                k8dVar.a = null;
                int[] iArr = k8dVar.b;
                if (iArr != null) {
                    GLES20.glDeleteTextures(3, iArr, 0);
                    k8dVar.b = null;
                }
                l8dVar.e = null;
                k5dVar.M.release();
                if (k5dVar.r != null) {
                    k5dVar.c("eglBase detach and release.");
                    k5dVar.r.detachCurrent();
                    k5dVar.r.release();
                    k5dVar.r = null;
                }
                k5dVar.e.clear();
                countDownLatch.countDown();
                return;
            case 23:
                ((k5d) this.c).c("Quitting render thread.");
                ((Looper) this.b).quit();
                return;
            case 24:
                k5d k5dVar2 = (k5d) this.c;
                w55 w55Var = (w55) this.b;
                l8d l8dVar2 = k5dVar2.s;
                j6d j6dVar2 = k5dVar2.w;
                if (k09.B(j6dVar2) && j6dVar2.g != null && (fArr = j6dVar2.k) != null) {
                    double asin = Math.asin(fArr[2]);
                    if (asin < 1.5707963267948966d && asin > -1.5707963267948966d) {
                        float[] fArr2 = j6dVar2.k;
                        float f = fArr2[1];
                        float f2 = fArr2[0];
                    }
                    float f3 = j6dVar2.l;
                    int i4 = (int) (j6dVar2.i[0] / f3);
                    int i5 = (int) (j6dVar2.j[0] / f3);
                    GLES20.glBindFramebuffer(36160, j6dVar2.g[0]);
                    GLES20.glFramebufferTexture2D(36160, 36064, 3553, j6dVar2.f[0], 0);
                    ByteBuffer allocateDirect = ByteBuffer.allocateDirect((i4 * i5) << 2);
                    GLES20.glReadPixels(0, 0, i4, i5, 6408, 5121, allocateDirect);
                    Bitmap createBitmap = Bitmap.createBitmap(i4, i5, Bitmap.Config.ARGB_8888);
                    createBitmap.copyPixelsFromBuffer(allocateDirect);
                    GLES20.glBindFramebuffer(36160, 0);
                    um5 um5Var = (um5) w55Var.b;
                    if (createBitmap != null && createBitmap.getPixel(0, 0) != 0) {
                        Utilities.stackBlurBitmap(createBitmap, Math.max(7, Math.max(createBitmap.getWidth(), createBitmap.getHeight()) / 180));
                        cn.g3(new af5(um5Var, createBitmap, (byte) 6));
                        return;
                    }
                    return;
                }
                return;
            case 25:
                h6d h6dVar = (h6d) this.c;
                h6dVar.Y.a(new p5d(h6dVar, (VoIPService) this.b, (byte) 1), true);
                return;
            case 26:
                h6d h6dVar2 = (h6d) this.c;
                ValueAnimator valueAnimator = (ValueAnimator) this.b;
                z6d.W = false;
                z6d.b();
                ViewPropertyAnimator duration = h6dVar2.O.animate().setDuration(150L);
                k93 k93Var = k93.f;
                duration.setInterpolator(k93Var).start();
                h6dVar2.L.animate().alpha(1.0f).setDuration(150L).setInterpolator(k93Var).start();
                h6dVar2.M.animate().alpha(1.0f).setDuration(150L).setInterpolator(k93Var).start();
                h6dVar2.R.animate().alpha(1.0f).setDuration(150L).setInterpolator(k93Var).start();
                h6dVar2.b0.animate().alpha(1.0f).setDuration(150L).setInterpolator(k93Var).start();
                h6dVar2.m0.animate().alpha(1.0f).setDuration(150L).setInterpolator(k93Var).start();
                h6dVar2.k0.animate().alpha(1.0f).setDuration(350L).setInterpolator(k93Var).start();
                h6dVar2.l0.animate().alpha(1.0f).setDuration(350L).setInterpolator(k93Var).start();
                h6dVar2.P0.animate().alpha(1.0f).setDuration(350L).setInterpolator(k93Var).start();
                valueAnimator.addListener(new w5d(h6dVar2, (byte) 2));
                valueAnimator.setDuration(350L);
                valueAnimator.setInterpolator(k93Var);
                valueAnimator.start();
                return;
            case 27:
                ((VoIPService) this.c).lambda$startScreenCapture$61((TLRPC.Updates) this.b);
                return;
            case 28:
                ((VoIPService) this.c).lambda$startGroupCall$24((TL_update.TL_updateGroupCall) this.b);
                return;
            default:
                ((VoIPService) this.c).lambda$startConferenceGroupCall$59((kv1) this.b);
                return;
        }
    }

    public yvc(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }
}
