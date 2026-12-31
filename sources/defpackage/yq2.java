package defpackage;

import android.app.Dialog;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.window.OnBackInvokedDispatcher;
public class yq2 extends Dialog implements w66, xx9 {
    public y66 a;
    public final yy b;
    public final tx7 c;

    public yq2(Context context, int i) {
        super(context, i);
        this.b = new yy(this);
        this.c = new tx7(new p92(this, (byte) 15));
    }

    public static final void b(yq2 yq2Var) {
        super.onBackPressed();
    }

    public final void a() {
        Window window = getWindow();
        window.getClass();
        View decorView = window.getDecorView();
        decorView.getClass();
        decorView.setTag(2131296731, this);
        Window window2 = getWindow();
        window2.getClass();
        View decorView2 = window2.getDecorView();
        decorView2.getClass();
        decorView2.setTag(2131296732, this);
        Window window3 = getWindow();
        window3.getClass();
        View decorView3 = window3.getDecorView();
        decorView3.getClass();
        decorView3.setTag(2131296733, this);
    }

    @Override
    public void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        view.getClass();
        a();
        super.addContentView(view, layoutParams);
    }

    @Override
    public final cq g() {
        return (cq) this.b.d;
    }

    @Override
    public final y66 m() {
        y66 y66Var = this.a;
        if (y66Var == null) {
            y66 y66Var2 = new y66(this);
            this.a = y66Var2;
            return y66Var2;
        }
        return y66Var;
    }

    @Override
    public final void onBackPressed() {
        this.c.a();
    }

    @Override
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (Build.VERSION.SDK_INT >= 33) {
            OnBackInvokedDispatcher onBackInvokedDispatcher = getOnBackInvokedDispatcher();
            onBackInvokedDispatcher.getClass();
            tx7 tx7Var = this.c;
            tx7Var.getClass();
            tx7Var.e = onBackInvokedDispatcher;
            tx7Var.b(tx7Var.g);
        }
        this.b.g(bundle);
        y66 y66Var = this.a;
        if (y66Var == null) {
            y66Var = new y66(this);
            this.a = y66Var;
        }
        y66Var.e(m66.ON_CREATE);
    }

    @Override
    public final Bundle onSaveInstanceState() {
        Bundle onSaveInstanceState = super.onSaveInstanceState();
        onSaveInstanceState.getClass();
        this.b.h(onSaveInstanceState);
        return onSaveInstanceState;
    }

    @Override
    public final void onStart() {
        super.onStart();
        y66 y66Var = this.a;
        if (y66Var == null) {
            y66Var = new y66(this);
            this.a = y66Var;
        }
        y66Var.e(m66.ON_RESUME);
    }

    @Override
    public void onStop() {
        y66 y66Var = this.a;
        if (y66Var == null) {
            y66Var = new y66(this);
            this.a = y66Var;
        }
        y66Var.e(m66.ON_DESTROY);
        this.a = null;
        super.onStop();
    }

    @Override
    public void setContentView(View view) {
        view.getClass();
        a();
        super.setContentView(view);
    }

    @Override
    public void setContentView(int i) {
        a();
        super.setContentView(i);
    }

    @Override
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        view.getClass();
        a();
        super.setContentView(view, layoutParams);
    }
}
