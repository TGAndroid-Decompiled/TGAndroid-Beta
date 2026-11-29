package defpackage;

import android.app.Dialog;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.window.OnBackInvokedDispatcher;
public class xr2 extends Dialog implements f56, ow9 {
    public h56 a;
    public final ry b;
    public final au7 c;

    public xr2(Context context, int i) {
        super(context, i);
        this.b = new ry(this);
        this.c = new au7(new rd2(this, (byte) 13));
    }

    public static final void b(xr2 xr2Var) {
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
    public final op g() {
        return (op) this.b.d;
    }

    @Override
    public final h56 m() {
        h56 h56Var = this.a;
        if (h56Var == null) {
            h56 h56Var2 = new h56(this);
            this.a = h56Var2;
            return h56Var2;
        }
        return h56Var;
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
            au7 au7Var = this.c;
            au7Var.getClass();
            au7Var.e = onBackInvokedDispatcher;
            au7Var.b(au7Var.g);
        }
        this.b.g(bundle);
        h56 h56Var = this.a;
        if (h56Var == null) {
            h56Var = new h56(this);
            this.a = h56Var;
        }
        h56Var.e(v46.ON_CREATE);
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
        h56 h56Var = this.a;
        if (h56Var == null) {
            h56Var = new h56(this);
            this.a = h56Var;
        }
        h56Var.e(v46.ON_RESUME);
    }

    @Override
    public void onStop() {
        h56 h56Var = this.a;
        if (h56Var == null) {
            h56Var = new h56(this);
            this.a = h56Var;
        }
        h56Var.e(v46.ON_DESTROY);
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
