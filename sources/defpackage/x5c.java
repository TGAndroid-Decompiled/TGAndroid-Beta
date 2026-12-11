package defpackage;

import android.content.Context;
import android.content.Intent;
import android.graphics.Rect;
import android.os.RemoteException;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.concurrent.Executor;
public final class x5c implements u49 {
    public final Object a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;
    public Object h;

    public x5c(Context context) {
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        this.d = layoutParams;
        this.e = new Rect();
        this.f = new int[2];
        this.h = new int[2];
        this.a = context;
        View inflate = LayoutInflater.from(context).inflate(2131492891, (ViewGroup) null);
        this.b = inflate;
        this.c = (TextView) inflate.findViewById(2131296515);
        layoutParams.setTitle(x5c.class.getSimpleName());
        layoutParams.packageName = context.getPackageName();
        layoutParams.type = 1002;
        layoutParams.width = -2;
        layoutParams.height = -2;
        layoutParams.format = -3;
        layoutParams.windowAnimations = 2131755014;
        layoutParams.flags = 24;
    }

    public static void d(FrameLayout frameLayout) {
        l55 l55Var = l55.e;
        Context context = frameLayout.getContext();
        int c = l55Var.c(context, m55.a);
        String b = egd.b(context, c);
        String c2 = egd.c(context, c);
        LinearLayout linearLayout = new LinearLayout(frameLayout.getContext());
        linearLayout.setOrientation(1);
        linearLayout.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
        frameLayout.addView(linearLayout);
        TextView textView = new TextView(frameLayout.getContext());
        textView.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
        textView.setText(b);
        linearLayout.addView(textView);
        Intent a = l55Var.a(c, context, null);
        if (a != null) {
            Button button = new Button(context);
            button.setId(16908313);
            button.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
            button.setText(c2);
            linearLayout.addView(button);
            button.setOnClickListener(new gf3(context, a));
        }
    }

    public final void a() {
        c(null);
        uz5 uz5Var = (uz5) this.c;
        if (uz5Var != null) {
            uz5Var.v();
            this.c = null;
        }
        this.d = null;
        this.e = null;
        this.f = null;
    }

    public final void b(xt9 xt9Var, ArrayList arrayList) {
        ewb ewbVar = (ewb) this.b;
        LinearLayout linearLayout = (LinearLayout) this.d;
        if (linearLayout != null) {
            linearLayout.removeAllViews();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                xm9 xm9Var = (xm9) obj;
                b99 b99Var = new b99(xt9Var.getContext(), xm9Var, ewbVar);
                b99Var.setPadding(am.M(8.0f), 0, am.M(12.0f), 0);
                b99Var.setBackground(jwb.Y(jwb.w0(jwb.i6, ewbVar), 0, 0));
                b99Var.setOnClickListener(new n15(this, xt9Var, xm9Var, (byte) 18));
                ((LinearLayout) this.d).addView(b99Var, b1f.o(-1, 48));
            }
        }
    }

    public final void c(xt9 xt9Var) {
        xt9 xt9Var2 = (xt9) this.h;
        if (xt9Var2 != xt9Var) {
            if (xt9Var2 != null) {
                xt9Var2.setShowCommandBackground(false);
            }
            this.h = xt9Var;
            if (xt9Var != null) {
                xt9Var.setShowCommandBackground(true);
            }
        }
    }

    public final void e(xt9 xt9Var, String str) {
        uz5 uz5Var;
        uz5 uz5Var2;
        if (str == null) {
            a();
            return;
        }
        ArrayList a = xm9.a(str);
        if (a.isEmpty()) {
            a();
            return;
        }
        c(xt9Var);
        if (((xt9) this.f) == xt9Var && a.equals((ArrayList) this.e) && (uz5Var2 = (uz5) this.c) != null && uz5Var2.G()) {
            return;
        }
        if (((xt9) this.f) == xt9Var && (uz5Var = (uz5) this.c) != null && uz5Var.G() && ((LinearLayout) this.d) != null) {
            this.e = a;
            b(xt9Var, a);
            ((uz5) this.c).R();
            return;
        }
        a();
        c(xt9Var);
        this.f = xt9Var;
        this.e = a;
        LinearLayout linearLayout = new LinearLayout(xt9Var.getContext());
        this.d = linearLayout;
        linearLayout.setOrientation(1);
        b(xt9Var, a);
        uz5 e = ((ym9) this.a).e(xt9Var.getEditText());
        e.h0 = true;
        e.s = (short) 0;
        e.t = false;
        e.r((LinearLayout) this.d, b1f.o(220, -2));
        e.p0 = am.M(240.0f);
        e.i = (byte) 3;
        e.d0(-am.M(12.0f), 0.0f);
        e.p = new b59(this, (byte) 19);
        e.w0 = true;
        if (e.G()) {
            e.F();
        }
        e.c0();
        this.c = e;
    }

    public final void f(sfd sfdVar) {
        if (((op9) this.b) != null) {
            sfdVar.b();
            return;
        }
        LinkedList linkedList = (LinkedList) this.c;
        if (linkedList == null) {
            linkedList = new LinkedList();
            this.c = linkedList;
        }
        linkedList.add(sfdVar);
        r6d r6dVar = (r6d) this.d;
        this.f = r6dVar;
        ArrayList arrayList = (ArrayList) this.h;
        Context context = (Context) this.a;
        if (r6dVar != null && ((op9) this.b) == null) {
            try {
                synchronized (qq6.class) {
                    qq6.a(context);
                }
                x9f a0 = uef.a(context).a0(new hy7(context));
                if (a0 != null) {
                    ((r6d) this.f).a(new op9((f6a) this.e, a0));
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        ((op9) this.b).q((c65) obj);
                    }
                    arrayList.clear();
                }
            } catch (RemoteException e) {
                t8d.j(e);
            } catch (e65 unused) {
            }
        }
    }

    @Override
    public final Object mo8get() {
        Object obj = new Object();
        wff wffVar = new wff((byte) 28);
        ?? obj2 = new Object();
        obj2.a = (Context) ((w64) this.a).b;
        obj2.b = (ll7) ((u49) this.b).mo8get();
        obj2.c = (rz9) ((u49) this.c).mo8get();
        obj2.d = (wo3) ((op9) this.d).mo8get();
        obj2.e = (Executor) ((u49) this.e).mo8get();
        obj2.f = (rz9) ((u49) this.f).mo8get();
        obj2.g = obj;
        obj2.h = wffVar;
        obj2.i = (rz9) ((u49) this.h).mo8get();
        return obj2;
    }

    public x5c(ym9 ym9Var, ewb ewbVar) {
        this.a = ym9Var;
        this.b = ewbVar;
    }

    public x5c(w64 w64Var, u49 u49Var, u49 u49Var2, op9 op9Var, u49 u49Var3, u49 u49Var4, u49 u49Var5) {
        this.a = w64Var;
        this.b = u49Var;
        this.c = u49Var2;
        this.d = op9Var;
        this.e = u49Var3;
        this.f = u49Var4;
        this.h = u49Var5;
    }

    public x5c(f6a f6aVar, Context context) {
        this.d = new r6d(this, (byte) 1);
        this.h = new ArrayList();
        this.e = f6aVar;
        this.a = context;
    }
}
