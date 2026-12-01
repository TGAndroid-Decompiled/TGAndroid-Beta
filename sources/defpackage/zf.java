package defpackage;

import android.content.Context;
import android.content.Intent;
import android.graphics.RectF;
import android.net.Uri;
import android.os.SystemClock;
import android.text.TextUtils;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.ProfileActivity;
public final class zf implements ed, pi7, pe3, fn3, rf7, oac {
    public final byte a;
    public final boolean b;
    public final Object c;
    public final Object d;
    public final Object e;

    public zf(x9b x9bVar, ohc ohcVar, Context context, boolean z) {
        this.a = (byte) 8;
        this.d = x9bVar;
        this.e = ohcVar;
        this.c = context;
        this.b = z;
    }

    @Override
    public final boolean b(TLRPC.TL_error tL_error) {
        RectF rectF = ProfileActivity.Z6;
        return ((ProfileActivity) this.c).E2((boolean[]) this.d, this.b, (e) this.e, tL_error);
    }

    @Override
    public final void c(TLRPC.TL_error tL_error, String str) {
        boolean z;
        ho3 ho3Var = (ho3) this.c;
        gn3 gn3Var = (gn3) this.d;
        gn3 gn3Var2 = (gn3) this.e;
        if (ho3Var.r != 4) {
            return;
        }
        if (str == null) {
            ho3Var.J(3);
            ho3Var.K = gn3Var;
            ho3Var.F.f(false);
            ho3Var.l(0L, 240L);
            if (!this.b) {
                ho3Var.J = null;
            }
            ho3Var.w.e(gn3Var.a(), false);
            xo3 xo3Var = ho3Var.w;
            if (ho3Var.J != null) {
                z = true;
            } else {
                z = false;
            }
            xo3Var.setRevert(z);
            ho3Var.G(false);
            ho3.K(tL_error);
            return;
        }
        gl.e3(new kw2(ho3Var, str, gn3Var2, (byte) 11), Math.max(0L, (ho3Var.W + 1200) - SystemClock.uptimeMillis()));
    }

    @Override
    public final void d(Exception exc) {
        mg9 mg9Var = (mg9) this.c;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) this.d;
        n80 n80Var = (n80) this.e;
        if (exc != null) {
            taskCompletionSource.trySetException(exc);
            return;
        }
        if (this.b) {
            boolean z = true;
            CountDownLatch countDownLatch = new CountDownLatch(1);
            new Thread(new b49(mg9Var, countDownLatch, (byte) 20)).start();
            ExecutorService executorService = aic.a;
            boolean z2 = false;
            try {
                long j = 2000000000;
                long nanoTime = System.nanoTime() + 2000000000;
                while (true) {
                    try {
                        try {
                            countDownLatch.await(j, TimeUnit.NANOSECONDS);
                            break;
                        } catch (InterruptedException unused) {
                            j = nanoTime - System.nanoTime();
                            z2 = true;
                        }
                    } catch (Throwable th) {
                        th = th;
                        if (z) {
                            Thread.currentThread().interrupt();
                        }
                        throw th;
                    }
                }
                if (z2) {
                    Thread.currentThread().interrupt();
                }
            } catch (Throwable th2) {
                th = th2;
                z = z2;
            }
        }
        taskCompletionSource.trySetResult(n80Var);
    }

    @Override
    public final de9 k(int i, y6c y6cVar, int[] iArr) {
        se3 se3Var = (se3) this.c;
        ne3 ne3Var = (ne3) this.d;
        se3Var.getClass();
        he3 he3Var = new he3(se3Var, ne3Var);
        int i2 = ((int[]) this.e)[i];
        lr5 p = or5.p();
        for (int i3 = 0; i3 < y6cVar.a; i3++) {
            p.c(new je3(i, y6cVar, i3, ne3Var, iArr[i3], this.b, he3Var, i2));
        }
        return p.f();
    }

    @Override
    public final void r(hd hdVar, int i) {
        TL_keyboard.PageButton pageButton;
        TL_keyboard.InlineButtonType inlineButtonType;
        long j;
        TL_keyboard.PageButton pageButton2;
        TL_keyboard.InlineButtonType inlineButtonType2 = null;
        d73 d73Var = null;
        switch (this.a) {
            case 0:
                boolean z = this.b;
                Context context = (Context) this.c;
                AtomicBoolean atomicBoolean = (AtomicBoolean) this.d;
                su2 su2Var = (su2) this.e;
                if (z) {
                    try {
                        Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                        intent.setData(Uri.parse("package:" + a.b.getPackageName()));
                        context.startActivity(intent);
                        return;
                    } catch (Exception e) {
                        zd4.g(e, true);
                        return;
                    }
                }
                atomicBoolean.set(true);
                su2Var.accept(Boolean.TRUE);
                return;
            case 1:
                ov1 ov1Var = (ov1) this.c;
                boolean z2 = this.b;
                ov1Var.getClass();
                ((fg7) this.d).z2 = 1;
                fg7.e1().edit().putInt("secretWebpage2", ov1Var.getMessagesController().z2).commit();
                ov1Var.Z5 = null;
                ov1Var.ub((CharSequence) this.e, z2);
                return;
            case 7:
                boolean z3 = this.b;
                we7 we7Var = (we7) this.c;
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) this.d;
                fn9 fn9Var = (fn9) this.e;
                int i2 = fn9Var.b;
                if (!z3) {
                    we7Var.run();
                    return;
                }
                String trim = editTextBoldCursor.getText().toString().trim();
                if (!TextUtils.isEmpty(trim)) {
                    TL_iv.pageBlockButtonRow d = fn9Var.d();
                    if (d != null && i2 >= 0 && i2 < d.buttons.size()) {
                        pageButton = d.buttons.get(i2);
                    } else {
                        pageButton = null;
                    }
                    if (pageButton == null) {
                        inlineButtonType = null;
                    } else {
                        inlineButtonType = pageButton.type;
                    }
                    long j2 = 0;
                    if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUserProfile) {
                        j = ((TL_keyboard.TL_inlineButtonTypeUserProfile) inlineButtonType).user_id;
                    } else {
                        j = 0;
                    }
                    if (j > 0) {
                        TL_keyboard.TL_inlineButtonTypeUserProfile tL_inlineButtonTypeUserProfile = new TL_keyboard.TL_inlineButtonTypeUserProfile();
                        TL_iv.pageBlockButtonRow d2 = fn9Var.d();
                        if (d2 != null && i2 >= 0 && i2 < d2.buttons.size()) {
                            pageButton2 = d2.buttons.get(i2);
                        } else {
                            pageButton2 = null;
                        }
                        if (pageButton2 != null) {
                            inlineButtonType2 = pageButton2.type;
                        }
                        if (inlineButtonType2 instanceof TL_keyboard.TL_inlineButtonTypeUserProfile) {
                            j2 = ((TL_keyboard.TL_inlineButtonTypeUserProfile) inlineButtonType2).user_id;
                        }
                        tL_inlineButtonTypeUserProfile.user_id = j2;
                        fn9Var.a(trim, tL_inlineButtonTypeUserProfile);
                        return;
                    }
                    return;
                }
                return;
            default:
                x9b x9bVar = (x9b) this.d;
                ohc ohcVar = (ohc) this.e;
                Context context2 = (Context) this.c;
                boolean z4 = this.b;
                String trim2 = x9bVar.getText().toString().trim();
                if (!TextUtils.isEmpty(trim2) && !TextUtils.isEmpty(gl.J3(trim2.toString()))) {
                    gl.u1(x9bVar);
                    if (!z4) {
                        d73Var = new d73();
                    }
                    hd hdVar2 = new hd(3, d73Var, context2);
                    hdVar2.q(250L);
                    ohcVar.a(trim2, new mq7(hdVar2, hdVar, x9bVar, (byte) 12));
                    return;
                }
                x9bVar.setErrorText(".");
                gl.B3(-6.0f, x9bVar, null);
                jx0.APP_ERROR.a();
                gl.F3(x9bVar);
                return;
        }
    }

    @Override
    public final void run(long j) {
        to2 to2Var = (to2) this.c;
        String str = (String) this.e;
        ((hd) this.d).dismiss();
        if (j == 0) {
            return;
        }
        to2Var.b = -j;
        to2Var.c = to2Var.getMessagesController().M0(Long.valueOf(j));
        to2Var.Z(str, this.b);
    }

    public zf(Object obj, Object obj2, boolean z, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
        this.e = obj3;
    }

    public zf(e eVar, kr7 kr7Var, CharSequence charSequence, boolean z, byte b) {
        this.a = b;
        this.c = eVar;
        this.d = kr7Var;
        this.e = charSequence;
        this.b = z;
    }

    public zf(boolean z, Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = z;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
    }
}
