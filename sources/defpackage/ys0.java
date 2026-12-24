package defpackage;

import android.content.DialogInterface;
import android.os.StatFs;
import android.text.TextUtils;
import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.camera.CameraController;
import org.telegram.messenger.camera.CameraView;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.LaunchActivity;
public final class ys0 implements Runnable {
    public final byte a;
    public final Object b;

    public ys0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = true;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((zs0) obj).a();
                return;
            case 1:
                ((at0) obj).a();
                return;
            case 2:
                eu0 eu0Var = (eu0) obj;
                if (eu0Var.isAttachedToWindow() && !eu0Var.c.canScrollVertically(1)) {
                    eu0Var.a();
                    return;
                }
                return;
            case 3:
                ((zw3) obj).requestFocus();
                return;
            case 4:
                s11.u(((mw0) obj).b.e.getContext(), "https://play.google.com/store/apps/details?id=com.google.android.webview");
                return;
            case 5:
                ((ay0) obj).invalidate();
                return;
            case 6:
                ((qo) obj).e();
                return;
            case 7:
                ry0 ry0Var = (ry0) ((eo) obj).c;
                DialogInterface.OnDismissListener onDismissListener = ry0Var.G0;
                if (onDismissListener != null) {
                    onDismissListener.onDismiss(ry0Var);
                }
                try {
                    ry0Var.E();
                    return;
                } catch (Exception e) {
                    zf4.g(e, true);
                    return;
                }
            case 8:
                try {
                    ((ky0) obj).b.E();
                    return;
                } catch (Exception e2) {
                    zf4.g(e2, true);
                    return;
                }
            case 9:
                iz0 iz0Var = (iz0) obj;
                if (iz0Var.mo21d() != null) {
                    iz0Var.mo21d().setDrawingFromOverlay(true);
                    return;
                }
                return;
            case 10:
                ((lz0) obj).f();
                return;
            case 11:
                m11 m11Var = (m11) obj;
                m11Var.d.C();
                m11Var.a.quitSafely();
                return;
            case 12:
                b41 b41Var = ((s21) obj).b;
                f31 f31Var = b41Var.e;
                f31Var.transitionRunningEnter = false;
                f31Var.onEnterTransitionEnd();
                if (b41Var.v) {
                    b41Var.i(true);
                    return;
                }
                return;
            case 13:
                bm.g(((TL_account.TL_businessChatLink) obj).link);
                j41.b0(LaunchActivity.R()).k(false).j();
                return;
            case 14:
                m71 m71Var = (m71) obj;
                m71Var.d.clear();
                m71Var.getMessagesController().k4.h(m71Var.e, m71Var.d);
                m71Var.Z();
                m71Var.finishFragment();
                return;
            case 15:
                ka2 ka2Var = (ka2) obj;
                ArrayList g1 = bm.g1();
                File file = (File) g1.get(0);
                file.getAbsolutePath();
                if (!TextUtils.isEmpty(hqa.c0)) {
                    int size = g1.size();
                    for (int i = 0; i < size; i++) {
                        File file2 = (File) g1.get(i);
                        if (file2.getAbsolutePath().startsWith(hqa.c0) && file2.canWrite()) {
                            file = file2;
                        }
                    }
                }
                try {
                    StatFs statFs = new StatFs(file.getPath());
                    bm.g3(new gr0(statFs.getBlockCountLong(), statFs.getBlockSizeLong(), statFs.getAvailableBlocksLong(), ka2Var));
                    return;
                } catch (Exception e3) {
                    zf4.g(e3, true);
                    return;
                }
            case 16:
                ((z71) obj).dismiss();
                return;
            case 17:
                ((ta1) ((u8) obj).b).l0(true);
                return;
            case 18:
                ((CameraController) obj).lambda$initCamera$1();
                return;
            case 19:
                wb1 wb1Var = (wb1) ((p1) obj).b;
                try {
                    CameraView cameraView = wb1Var.d;
                    cameraView.focusToPoint(cameraView.getWidth() / 2, wb1Var.d.getHeight() / 2, false);
                } catch (Exception unused) {
                }
                CameraView cameraView2 = wb1Var.d;
                if (cameraView2 != null) {
                    wb1Var.h0(cameraView2.getTextureView().getBitmap());
                    return;
                }
                return;
            case 20:
                nc1 nc1Var = (nc1) obj;
                if (nf6.e(512)) {
                    nc1Var.invalidateSelf();
                    return;
                }
                return;
            case 21:
                ((vc1) obj).c.a0 = false;
                return;
            case 22:
                ((zc1) obj).invalidateSelf();
                return;
            case 23:
                Runnable runnable = ((qd1) obj).d;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 24:
                rd1 rd1Var = (rd1) obj;
                rd1Var.h = null;
                rd1Var.g = null;
                ((Runnable) rd1Var.f).run();
                return;
            case 25:
                fg1 fg1Var = (fg1) obj;
                String str = fg1Var.r;
                if (str == null || str.length() > 0) {
                    fg1Var.n = true;
                    if (fg1Var.w.size() > 0) {
                        z = false;
                    }
                    fg1Var.d0(z);
                    fg1Var.n = false;
                    return;
                }
                return;
            case 26:
                xg1 xg1Var = (xg1) obj;
                if (xg1Var.W != -1) {
                    xg1Var.Y.getNotificationCenter().j(xg1Var.W);
                    xg1Var.W = -1;
                }
                if (l21.a) {
                    zf4.b("admin logs chatItemAnimator enable notifications");
                    return;
                }
                return;
            case 27:
                fh1 fh1Var = ((eh1) obj).f;
                fh1Var.getNotificationCenter().j(fh1Var.L0);
                return;
            case 28:
                f10 f10Var = (f10) obj;
                Runnable runnable2 = (Runnable) f10Var.w;
                f10Var.w = null;
                if (runnable2 != null) {
                    runnable2.run();
                    return;
                }
                return;
            default:
                ((rd) obj).a(Boolean.FALSE);
                return;
        }
    }
}
