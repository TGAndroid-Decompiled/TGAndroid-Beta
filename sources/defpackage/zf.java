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
public final class zf implements ed, mg7, rd3, lm3, od7, z7c {
    public final byte a;
    public final boolean b;
    public final Object c;
    public final Object d;
    public final Object e;

    public zf(l7b l7bVar, zec zecVar, Context context, boolean z) {
        this.a = (byte) 8;
        this.d = l7bVar;
        this.e = zecVar;
        this.c = context;
        this.b = z;
    }

    @Override
    public final boolean b(TLRPC.TL_error tL_error) {
        RectF rectF = ProfileActivity.Z6;
        return ((ProfileActivity) this.c).D2((boolean[]) this.d, this.b, (e) this.e, tL_error);
    }

    @Override
    public final void c(TLRPC.TL_error tL_error, String str) {
        boolean z;
        ln3 ln3Var = (ln3) this.c;
        mm3 mm3Var = (mm3) this.d;
        mm3 mm3Var2 = (mm3) this.e;
        if (ln3Var.r != 4) {
            return;
        }
        if (str == null) {
            ln3Var.J(3);
            ln3Var.K = mm3Var;
            ln3Var.F.f(false);
            ln3Var.l(0L, 240L);
            if (!this.b) {
                ln3Var.J = null;
            }
            ln3Var.w.e(mm3Var.a(), false);
            bo3 bo3Var = ln3Var.w;
            if (ln3Var.J != null) {
                z = true;
            } else {
                z = false;
            }
            bo3Var.setRevert(z);
            ln3Var.G(false);
            ln3.K(tL_error);
            return;
        }
        gl.e3(new lv2(ln3Var, str, mm3Var2, (byte) 12), Math.max(0L, (ln3Var.W + 1200) - SystemClock.uptimeMillis()));
    }

    @Override
    public final void e(Exception exc) {
        be9 be9Var = (be9) this.c;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) this.d;
        d80 d80Var = (d80) this.e;
        if (exc != null) {
            taskCompletionSource.trySetException(exc);
            return;
        }
        if (this.b) {
            boolean z = true;
            CountDownLatch countDownLatch = new CountDownLatch(1);
            new Thread(new v19(be9Var, countDownLatch, (byte) 18)).start();
            ExecutorService executorService = lfc.a;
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
        taskCompletionSource.trySetResult(d80Var);
    }

    @Override
    public final rb9 f(int i, k4c k4cVar, int[] iArr) {
        ud3 ud3Var = (ud3) this.c;
        pd3 pd3Var = (pd3) this.d;
        ud3Var.getClass();
        kd3 kd3Var = new kd3(ud3Var, pd3Var);
        int i2 = ((int[]) this.e)[i];
        lp5 p = op5.p();
        for (int i3 = 0; i3 < k4cVar.a; i3++) {
            p.c(new ld3(i, k4cVar, i3, pd3Var, iArr[i3], this.b, kd3Var, i2));
        }
        return p.f();
    }

    @Override
    public final void run(long j) {
        zn2 zn2Var = (zn2) this.c;
        String str = (String) this.e;
        ((hd) this.d).dismiss();
        if (j == 0) {
            return;
        }
        zn2Var.b = -j;
        zn2Var.c = zn2Var.getMessagesController().M0(Long.valueOf(j));
        zn2Var.X(str, this.b);
    }

    @Override
    public final void w(hd hdVar, int i) {
        TL_keyboard.PageButton pageButton;
        TL_keyboard.InlineButtonType inlineButtonType;
        long j;
        TL_keyboard.PageButton pageButton2;
        TL_keyboard.InlineButtonType inlineButtonType2 = null;
        g63 g63Var = null;
        switch (this.a) {
            case 0:
                boolean z = this.b;
                Context context = (Context) this.c;
                AtomicBoolean atomicBoolean = (AtomicBoolean) this.d;
                yt2 yt2Var = (yt2) this.e;
                if (z) {
                    try {
                        Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                        intent.setData(Uri.parse("package:" + a.b.getPackageName()));
                        context.startActivity(intent);
                        return;
                    } catch (Exception e) {
                        yc4.g(e, true);
                        return;
                    }
                }
                atomicBoolean.set(true);
                yt2Var.accept(Boolean.TRUE);
                return;
            case 1:
                cv1 cv1Var = (cv1) this.c;
                boolean z2 = this.b;
                cv1Var.getClass();
                ((ce7) this.d).z2 = 1;
                ce7.e1().edit().putInt("secretWebpage2", cv1Var.getMessagesController().z2).commit();
                cv1Var.Z5 = null;
                cv1Var.tb((CharSequence) this.e, z2);
                return;
            case 7:
                boolean z3 = this.b;
                tc7 tc7Var = (tc7) this.c;
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) this.d;
                uk9 uk9Var = (uk9) this.e;
                int i2 = uk9Var.b;
                if (!z3) {
                    tc7Var.run();
                    return;
                }
                String trim = editTextBoldCursor.getText().toString().trim();
                if (!TextUtils.isEmpty(trim)) {
                    TL_iv.pageBlockButtonRow d = uk9Var.d();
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
                        TL_iv.pageBlockButtonRow d2 = uk9Var.d();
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
                        uk9Var.a(trim, tL_inlineButtonTypeUserProfile);
                        return;
                    }
                    return;
                }
                return;
            default:
                l7b l7bVar = (l7b) this.d;
                zec zecVar = (zec) this.e;
                Context context2 = (Context) this.c;
                boolean z4 = this.b;
                String trim2 = l7bVar.getText().toString().trim();
                if (!TextUtils.isEmpty(trim2) && !TextUtils.isEmpty(gl.J3(trim2.toString()))) {
                    gl.u1(l7bVar);
                    if (!z4) {
                        g63Var = new g63();
                    }
                    hd hdVar2 = new hd(3, g63Var, context2);
                    hdVar2.q(250L);
                    zecVar.a(trim2, new uu7(hdVar2, hdVar, l7bVar, (byte) 11));
                    return;
                }
                l7bVar.setErrorText(".");
                gl.B3(-6.0f, l7bVar, null);
                yw0.APP_ERROR.a();
                gl.F3(l7bVar);
                return;
        }
    }

    public zf(Object obj, Object obj2, boolean z, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
        this.e = obj3;
    }

    public zf(e eVar, ap7 ap7Var, CharSequence charSequence, boolean z, byte b) {
        this.a = b;
        this.c = eVar;
        this.d = ap7Var;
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
