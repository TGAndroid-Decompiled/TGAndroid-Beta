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
public final class z7c implements a69 {
    public final Object a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;
    public Object h;

    public z7c(Context context) {
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        this.d = layoutParams;
        this.e = new Rect();
        this.f = new int[2];
        this.h = new int[2];
        this.a = context;
        View inflate = LayoutInflater.from(context).inflate(2131492891, (ViewGroup) null);
        this.b = inflate;
        this.c = (TextView) inflate.findViewById(2131296515);
        layoutParams.setTitle(z7c.class.getSimpleName());
        layoutParams.packageName = context.getPackageName();
        layoutParams.type = 1002;
        layoutParams.width = -2;
        layoutParams.height = -2;
        layoutParams.format = -3;
        layoutParams.windowAnimations = 2131755014;
        layoutParams.flags = 24;
    }

    public static void d(FrameLayout frameLayout) {
        e65 e65Var = e65.e;
        Context context = frameLayout.getContext();
        int c = e65Var.c(context, f65.a);
        String b = hid.b(context, c);
        String c2 = hid.c(context, c);
        LinearLayout linearLayout = new LinearLayout(frameLayout.getContext());
        linearLayout.setOrientation(1);
        linearLayout.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
        frameLayout.addView(linearLayout);
        TextView textView = new TextView(frameLayout.getContext());
        textView.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
        textView.setText(b);
        linearLayout.addView(textView);
        Intent a = e65Var.a(c, context, null);
        if (a != null) {
            Button button = new Button(context);
            button.setId(16908313);
            button.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
            button.setText(c2);
            linearLayout.addView(button);
            button.setOnClickListener(new tf3(context, a));
        }
    }

    public final void a() {
        c(null);
        t06 t06Var = (t06) this.c;
        if (t06Var != null) {
            t06Var.v();
            this.c = null;
        }
        this.d = null;
        this.e = null;
        this.f = null;
    }

    public final void b(gv9 gv9Var, ArrayList arrayList) {
        ayb aybVar = (ayb) this.b;
        LinearLayout linearLayout = (LinearLayout) this.d;
        if (linearLayout != null) {
            linearLayout.removeAllViews();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                go9 go9Var = (go9) obj;
                ga9 ga9Var = new ga9(gv9Var.getContext(), go9Var, aybVar);
                ga9Var.setPadding(bm.M(8.0f), 0, bm.M(12.0f), 0);
                ga9Var.setBackground(eyb.V(eyb.u0(eyb.c6, aybVar), 0, 0));
                ga9Var.setOnClickListener(new ux4(this, gv9Var, go9Var, (byte) 19));
                ((LinearLayout) this.d).addView(ga9Var, j3f.o(-1, 48));
            }
        }
    }

    public final void c(gv9 gv9Var) {
        gv9 gv9Var2 = (gv9) this.h;
        if (gv9Var2 != gv9Var) {
            if (gv9Var2 != null) {
                gv9Var2.setShowCommandBackground(false);
            }
            this.h = gv9Var;
            if (gv9Var != null) {
                gv9Var.setShowCommandBackground(true);
            }
        }
    }

    public final void e(gv9 gv9Var, String str) {
        t06 t06Var;
        t06 t06Var2;
        if (str == null) {
            a();
            return;
        }
        ArrayList a = go9.a(str);
        if (a.isEmpty()) {
            a();
            return;
        }
        c(gv9Var);
        if (((gv9) this.f) == gv9Var && a.equals((ArrayList) this.e) && (t06Var2 = (t06) this.c) != null && t06Var2.G()) {
            return;
        }
        if (((gv9) this.f) == gv9Var && (t06Var = (t06) this.c) != null && t06Var.G() && ((LinearLayout) this.d) != null) {
            this.e = a;
            b(gv9Var, a);
            ((t06) this.c).R();
            return;
        }
        a();
        c(gv9Var);
        this.f = gv9Var;
        this.e = a;
        LinearLayout linearLayout = new LinearLayout(gv9Var.getContext());
        this.d = linearLayout;
        linearLayout.setOrientation(1);
        b(gv9Var, a);
        t06 d = ((ho9) this.a).d(gv9Var.getEditText());
        d.h0 = true;
        d.s = (short) 0;
        d.t = false;
        d.r((LinearLayout) this.d, j3f.o(220, -2));
        d.p0 = bm.M(240.0f);
        d.i = (byte) 3;
        d.d0(-bm.M(12.0f), 0.0f);
        d.p = new j49(this, (byte) 22);
        d.w0 = true;
        if (d.G()) {
            d.F();
        }
        d.c0();
        this.c = d;
    }

    public final void f(vhd vhdVar) {
        if (((cn9) this.b) != null) {
            vhdVar.b();
            return;
        }
        LinkedList linkedList = (LinkedList) this.c;
        if (linkedList == null) {
            linkedList = new LinkedList();
            this.c = linkedList;
        }
        linkedList.add(vhdVar);
        s89 s89Var = (s89) this.d;
        this.f = s89Var;
        ArrayList arrayList = (ArrayList) this.h;
        Context context = (Context) this.a;
        if (s89Var != null && ((cn9) this.b) == null) {
            try {
                synchronized (nr6.class) {
                    nr6.a(context);
                }
                ccf a0 = zgf.a(context).a0(new iz7(context));
                if (a0 != null) {
                    ((s89) this.f).s(new cn9((n7a) this.e, a0));
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        ((cn9) this.b).s((v65) obj);
                    }
                    arrayList.clear();
                }
            } catch (RemoteException e) {
                zad.g(e);
            } catch (x65 unused) {
            }
        }
    }

    @Override
    public final Object mo22get() {
        Object obj = new Object();
        aif aifVar = new aif((byte) 28);
        ?? obj2 = new Object();
        obj2.a = (Context) ((pd3) this.a).b;
        obj2.b = (mm7) ((a69) this.b).mo22get();
        obj2.c = (b1a) ((a69) this.c).mo22get();
        obj2.d = (lp3) ((cn9) this.d).mo22get();
        obj2.e = (Executor) ((a69) this.e).mo22get();
        obj2.f = (b1a) ((a69) this.f).mo22get();
        obj2.g = obj;
        obj2.h = aifVar;
        obj2.i = (b1a) ((a69) this.h).mo22get();
        return obj2;
    }

    public z7c(ho9 ho9Var, ayb aybVar) {
        this.a = ho9Var;
        this.b = aybVar;
    }

    public z7c(pd3 pd3Var, a69 a69Var, a69 a69Var2, cn9 cn9Var, a69 a69Var3, a69 a69Var4, a69 a69Var5) {
        this.a = pd3Var;
        this.b = a69Var;
        this.c = a69Var2;
        this.d = cn9Var;
        this.e = a69Var3;
        this.f = a69Var4;
        this.h = a69Var5;
    }

    public z7c(n7a n7aVar, Context context) {
        this.d = new s89(this, (byte) 22);
        this.h = new ArrayList();
        this.e = n7aVar;
        this.a = context;
    }
}
