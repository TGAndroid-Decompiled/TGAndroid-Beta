package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class xk2 extends vy0 {
    public final Drawable h1;
    public final ArrayList i1;
    public final uk2 j1;
    public final wk2 k1;
    public final boolean l1;
    public int m1;
    public final int[] n1;
    public final byte o1;
    public int p1;
    public boolean q1;
    public rg1 r1;
    public int s1;
    public int t1;
    public int u1;

    public xk2(Activity activity, TLRPC.Chat chat) {
        super(1, (iwb) null, (Context) activity, false);
        int i;
        ArrayList arrayList = new ArrayList();
        this.i1 = arrayList;
        int i2 = 2;
        this.n1 = new int[2];
        this.l1 = true;
        this.u0 = false;
        TLRPC.ChatFull N0 = xi7.s1(this.a).N0(chat.id);
        if (N0 != null) {
            i = N0.ttl_period;
        } else {
            i = 0;
        }
        if (i == 0) {
            this.o1 = (byte) 0;
            this.p1 = 0;
            i2 = 0;
        } else if (i == 86400) {
            this.o1 = (byte) 1;
            this.p1 = 1;
            i2 = 1;
        } else if (i == 604800) {
            this.o1 = (byte) 2;
            this.p1 = 2;
        } else {
            i2 = 3;
            this.o1 = (byte) 3;
            this.p1 = 3;
        }
        Drawable mutate = activity.getResources().getDrawable(2131232755).mutate();
        this.h1 = mutate;
        int i3 = nwb.h5;
        mutate.setColorFilter(new PorterDuffColorFilter(nwb.w0(i3, this.H0), PorterDuff.Mode.MULTIPLY));
        tk2 tk2Var = new tk2(this, activity);
        tk2Var.setFillViewport(true);
        tk2Var.setWillNotDraw(false);
        tk2Var.setClipToPadding(false);
        int i4 = this.s0;
        tk2Var.setPadding(i4, 0, i4, 0);
        this.b = tk2Var;
        uk2 uk2Var = new uk2(this, activity);
        this.j1 = uk2Var;
        uk2Var.setOrientation(1);
        tk2Var.addView(uk2Var, k1f.x(-1, -2, 80));
        this.N = uk2Var;
        njc.h(this.a).e();
        xi7.s1(this.a);
        ?? imageView = new ImageView(activity);
        imageView.setAutoRepeat(false);
        imageView.f(2131624324, 120, 120, null);
        imageView.setPadding(0, bm.M(20.0f), 0, 0);
        imageView.d();
        uk2Var.addView((View) imageView, k1f.t(160, 160, 49, 17, 0, 17, 0));
        TextView textView = new TextView(activity);
        js8.v(textView, 1, 24.0f);
        js8.x(textView, nwb.j5, null, null, 2131753854);
        uk2Var.addView(textView, k1f.t(-2, -2, 49, 17, 18, 17, 0));
        TextView textView2 = new TextView(activity);
        textView2.setTextSize(1, 14.0f);
        lxb.X(textView2, nwb.r5, null);
        textView2.setGravity(1);
        if (we2.T(chat) && !chat.megagroup) {
            textView2.setText(kh6.M0(2131753856, null));
        } else {
            textView2.setText(kh6.M0(2131753855, null));
        }
        uk2Var.addView(textView2, k1f.t(-2, -2, 49, 30, 22, 30, 20));
        kva kvaVar = new kva(activity, null);
        kvaVar.setCallback(new vk2(this, tk2Var));
        kvaVar.b(i2, null, kh6.M0(2131753834, null), kh6.M0(2131753864, null), kh6.M0(2131753863, null), kh6.M0(2131753865, null));
        uk2Var.addView(kvaVar, k1f.k(0.0f, 8.0f, 0.0f, 0.0f, -1, -2));
        FrameLayout frameLayout = new FrameLayout(activity);
        zo2 zo2Var = new zo2(new ColorDrawable(nwb.w0(nwb.a7, this.H0)), nwb.X0(activity, 2131231236, nwb.b7));
        zo2Var.x = true;
        frameLayout.setBackgroundDrawable(zo2Var);
        arrayList.add(zo2Var);
        uk2Var.addView(frameLayout, k1f.o(-1, -2));
        wtb wtbVar = new wtb(activity, null);
        wtbVar.setText(kh6.M0(2131753837, null));
        frameLayout.addView(wtbVar);
        wk2 wk2Var = new wk2(activity);
        this.k1 = wk2Var;
        lxb.h(i3, null, wk2Var);
        wk2Var.setText(kh6.M0(2131753830, null));
        wk2Var.a.setOnClickListener(new u81(this, (byte) 16));
        frameLayout.addView(wk2Var);
        z0(false);
    }

    @Override
    public final boolean A() {
        return false;
    }

    @Override
    public final void l0() {
        ArrayList arrayList = this.i1;
        try {
            super.l0();
            int w0 = nwb.w0(nwb.a7, this.H0);
            int w02 = nwb.w0(nwb.b7, this.H0);
            if (w0 != this.t1 || w02 != this.u1) {
                this.t1 = w0;
                this.u1 = w02;
                for (int i = 0; i < arrayList.size(); i++) {
                    zo2 zo2Var = (zo2) arrayList.get(i);
                    nwb.B1(zo2Var, w0, false);
                    if (zo2Var.b != null) {
                        nwb.B1(zo2Var, w02, true);
                    }
                    zo2Var.invalidateSelf();
                }
            }
            int w03 = nwb.w0(nwb.h5, this.H0);
            Drawable drawable = this.h1;
            if (drawable != null && w03 != this.s1) {
                this.s1 = w03;
                drawable.setColorFilter(new PorterDuffColorFilter(w03, PorterDuff.Mode.MULTIPLY));
            }
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    public final void y0() {
        float f;
        View childAt = this.j1.getChildAt(0);
        int[] iArr = this.n1;
        childAt.getLocationInWindow(iArr);
        int i = iArr[1];
        if (this.l1) {
            f = 6.0f;
        } else {
            f = 19.0f;
        }
        int max = Math.max(i - bm.M(f), 0);
        if (this.m1 != max) {
            this.m1 = max;
            this.b.invalidate();
        }
    }

    public final void z0(boolean z) {
        byte b = this.o1;
        int i = this.p1;
        wk2 wk2Var = this.k1;
        if (b == i && !this.l1) {
            if (z) {
                wk2Var.animate().alpha(0.0f).setDuration(180L).start();
                return;
            }
            wk2Var.setVisibility(4);
            wk2Var.setAlpha(0.0f);
            return;
        }
        wk2Var.setVisibility(0);
        if (z) {
            wk2Var.animate().alpha(1.0f).setDuration(180L).start();
        } else {
            wk2Var.setAlpha(1.0f);
        }
    }
}
