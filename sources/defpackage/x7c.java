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
public final class x7c implements z59 {
    public final Object a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;
    public Object h;

    public x7c(Context context) {
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        this.d = layoutParams;
        this.e = new Rect();
        this.f = new int[2];
        this.h = new int[2];
        this.a = context;
        View inflate = LayoutInflater.from(context).inflate(2131492891, (ViewGroup) null);
        this.b = inflate;
        this.c = (TextView) inflate.findViewById(2131296515);
        layoutParams.setTitle(x7c.class.getSimpleName());
        layoutParams.packageName = context.getPackageName();
        layoutParams.type = 1002;
        layoutParams.width = -2;
        layoutParams.height = -2;
        layoutParams.format = -3;
        layoutParams.windowAnimations = 2131755014;
        layoutParams.flags = 24;
    }

    public static void d(FrameLayout frameLayout) {
        d65 d65Var = d65.e;
        Context context = frameLayout.getContext();
        int c = d65Var.c(context, e65.a);
        String b = fid.b(context, c);
        String c2 = fid.c(context, c);
        LinearLayout linearLayout = new LinearLayout(frameLayout.getContext());
        linearLayout.setOrientation(1);
        linearLayout.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
        frameLayout.addView(linearLayout);
        TextView textView = new TextView(frameLayout.getContext());
        textView.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
        textView.setText(b);
        linearLayout.addView(textView);
        Intent a = d65Var.a(c, context, null);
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
        s06 s06Var = (s06) this.c;
        if (s06Var != null) {
            s06Var.v();
            this.c = null;
        }
        this.d = null;
        this.e = null;
        this.f = null;
    }

    public final void b(fv9 fv9Var, ArrayList arrayList) {
        yxb yxbVar = (yxb) this.b;
        LinearLayout linearLayout = (LinearLayout) this.d;
        if (linearLayout != null) {
            linearLayout.removeAllViews();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                fo9 fo9Var = (fo9) obj;
                fa9 fa9Var = new fa9(fv9Var.getContext(), fo9Var, yxbVar);
                fa9Var.setPadding(bm.M(8.0f), 0, bm.M(12.0f), 0);
                fa9Var.setBackground(cyb.V(cyb.u0(cyb.c6, yxbVar), 0, 0));
                fa9Var.setOnClickListener(new tx4(this, fv9Var, fo9Var, (byte) 19));
                ((LinearLayout) this.d).addView(fa9Var, h3f.o(-1, 48));
            }
        }
    }

    public final void c(fv9 fv9Var) {
        fv9 fv9Var2 = (fv9) this.h;
        if (fv9Var2 != fv9Var) {
            if (fv9Var2 != null) {
                fv9Var2.setShowCommandBackground(false);
            }
            this.h = fv9Var;
            if (fv9Var != null) {
                fv9Var.setShowCommandBackground(true);
            }
        }
    }

    public final void e(fv9 fv9Var, String str) {
        s06 s06Var;
        s06 s06Var2;
        if (str == null) {
            a();
            return;
        }
        ArrayList a = fo9.a(str);
        if (a.isEmpty()) {
            a();
            return;
        }
        c(fv9Var);
        if (((fv9) this.f) == fv9Var && a.equals((ArrayList) this.e) && (s06Var2 = (s06) this.c) != null && s06Var2.G()) {
            return;
        }
        if (((fv9) this.f) == fv9Var && (s06Var = (s06) this.c) != null && s06Var.G() && ((LinearLayout) this.d) != null) {
            this.e = a;
            b(fv9Var, a);
            ((s06) this.c).R();
            return;
        }
        a();
        c(fv9Var);
        this.f = fv9Var;
        this.e = a;
        LinearLayout linearLayout = new LinearLayout(fv9Var.getContext());
        this.d = linearLayout;
        linearLayout.setOrientation(1);
        b(fv9Var, a);
        s06 d = ((go9) this.a).d(fv9Var.getEditText());
        d.h0 = true;
        d.s = (short) 0;
        d.t = false;
        d.r((LinearLayout) this.d, h3f.o(220, -2));
        d.p0 = bm.M(240.0f);
        d.i = (byte) 3;
        d.d0(-bm.M(12.0f), 0.0f);
        d.p = new i49(this, (byte) 22);
        d.w0 = true;
        if (d.G()) {
            d.F();
        }
        d.c0();
        this.c = d;
    }

    public final void f(thd thdVar) {
        if (((bn9) this.b) != null) {
            thdVar.b();
            return;
        }
        LinkedList linkedList = (LinkedList) this.c;
        if (linkedList == null) {
            linkedList = new LinkedList();
            this.c = linkedList;
        }
        linkedList.add(thdVar);
        r89 r89Var = (r89) this.d;
        this.f = r89Var;
        ArrayList arrayList = (ArrayList) this.h;
        Context context = (Context) this.a;
        if (r89Var != null && ((bn9) this.b) == null) {
            try {
                synchronized (mr6.class) {
                    mr6.a(context);
                }
                acf a0 = xgf.a(context).a0(new hz7(context));
                if (a0 != null) {
                    ((r89) this.f).s(new bn9((m7a) this.e, a0));
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        ((bn9) this.b).s((u65) obj);
                    }
                    arrayList.clear();
                }
            } catch (RemoteException e) {
                xad.g(e);
            } catch (w65 unused) {
            }
        }
    }

    @Override
    public final Object mo22get() {
        Object obj = new Object();
        yhf yhfVar = new yhf((byte) 28);
        ?? obj2 = new Object();
        obj2.a = (Context) ((pd3) this.a).b;
        obj2.b = (lm7) ((z59) this.b).mo22get();
        obj2.c = (a1a) ((z59) this.c).mo22get();
        obj2.d = (lp3) ((bn9) this.d).mo22get();
        obj2.e = (Executor) ((z59) this.e).mo22get();
        obj2.f = (a1a) ((z59) this.f).mo22get();
        obj2.g = obj;
        obj2.h = yhfVar;
        obj2.i = (a1a) ((z59) this.h).mo22get();
        return obj2;
    }

    public x7c(go9 go9Var, yxb yxbVar) {
        this.a = go9Var;
        this.b = yxbVar;
    }

    public x7c(pd3 pd3Var, z59 z59Var, z59 z59Var2, bn9 bn9Var, z59 z59Var3, z59 z59Var4, z59 z59Var5) {
        this.a = pd3Var;
        this.b = z59Var;
        this.c = z59Var2;
        this.d = bn9Var;
        this.e = z59Var3;
        this.f = z59Var4;
        this.h = z59Var5;
    }

    public x7c(m7a m7aVar, Context context) {
        this.d = new r89(this, (byte) 22);
        this.h = new ArrayList();
        this.e = m7aVar;
        this.a = context;
    }
}
