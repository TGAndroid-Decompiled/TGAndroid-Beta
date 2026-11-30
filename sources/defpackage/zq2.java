package defpackage;

import android.app.Application;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.os.Trace;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicInteger;
public abstract class zq2 extends yq2 implements rlc, rg5, mx9 {
    public final CopyOnWriteArrayList E;
    public final CopyOnWriteArrayList F;
    public final CopyOnWriteArrayList G;
    public final CopyOnWriteArrayList H;
    public boolean I;
    public boolean J;
    public final dx2 b;
    public final cn3 c;
    public final p56 d;
    public final qx e;
    public qlc f;
    public nx9 h;
    public yu7 n;
    public final xq2 r;
    public final qx s;
    public final AtomicInteger w;
    public final tq2 x;
    public final CopyOnWriteArrayList y;

    public zq2() {
        dx2 dx2Var = new dx2();
        this.b = dx2Var;
        this.c = new cn3(new fe2(this, (byte) 9));
        p56 p56Var = new p56(this);
        this.d = p56Var;
        qx qxVar = new qx(this);
        this.e = qxVar;
        this.n = null;
        xq2 xq2Var = new xq2(this);
        this.r = xq2Var;
        this.s = new qx(xq2Var, new qq2(this, (byte) 0));
        this.w = new AtomicInteger();
        this.x = new tq2(this);
        this.y = new CopyOnWriteArrayList();
        this.E = new CopyOnWriteArrayList();
        this.F = new CopyOnWriteArrayList();
        this.G = new CopyOnWriteArrayList();
        this.H = new CopyOnWriteArrayList();
        this.I = false;
        this.J = false;
        p56Var.a(new uq2(this, (byte) 0));
        p56Var.a(new uq2(this, (byte) 1));
        p56Var.a(new uq2(this, (byte) 2));
        qxVar.f();
        amd.b(this);
        if (Build.VERSION.SDK_INT <= 23) {
            uq2 uq2Var = new uq2();
            uq2Var.b = this;
            p56Var.a(uq2Var);
        }
        ((oo) qxVar.d).f("android:support:activity-result", new rq2(this, (byte) 0));
        sq2 sq2Var = new sq2(this, (byte) 0);
        if (((zq2) dx2Var.c) != null) {
            sq2Var.a();
        }
        ((CopyOnWriteArraySet) dx2Var.b).add(sq2Var);
    }

    public static void n(zq2 zq2Var) {
        super.onBackPressed();
    }

    @Override
    public final void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        r();
        this.r.a(getWindow().getDecorView());
        super.addContentView(view, layoutParams);
    }

    @Override
    public final plc c() {
        Bundle bundle;
        nx9 nx9Var = this.h;
        if (nx9Var == null) {
            Application application = getApplication();
            if (getIntent() != null) {
                bundle = getIntent().getExtras();
            } else {
                bundle = null;
            }
            nx9Var = new nx9(application, this, bundle);
            this.h = nx9Var;
        }
        return nx9Var;
    }

    @Override
    public final am7 d() {
        am7 am7Var = new am7();
        LinkedHashMap linkedHashMap = (LinkedHashMap) am7Var.a;
        if (getApplication() != null) {
            linkedHashMap.put(olc.I, getApplication());
        }
        linkedHashMap.put(amd.a, this);
        linkedHashMap.put(amd.b, this);
        if (getIntent() != null && getIntent().getExtras() != null) {
            linkedHashMap.put(amd.c, getIntent().getExtras());
        }
        return am7Var;
    }

    @Override
    public final qlc f() {
        if (getApplication() != null) {
            qlc qlcVar = this.f;
            if (qlcVar == null) {
                wq2 wq2Var = (wq2) getLastNonConfigurationInstance();
                if (wq2Var != null) {
                    this.f = wq2Var.a;
                }
                qlc qlcVar2 = this.f;
                if (qlcVar2 == null) {
                    qlc qlcVar3 = new qlc();
                    this.f = qlcVar3;
                    return qlcVar3;
                }
                return qlcVar2;
            }
            return qlcVar;
        }
        llb.g("Your activity is not yet attached to the Application instance. You can't request ViewModel before onCreate call.");
        return null;
    }

    @Override
    public final oo g() {
        return (oo) this.e.d;
    }

    @Override
    public final p56 m() {
        return this.d;
    }

    public final void o(yt2 yt2Var) {
        this.y.add(yt2Var);
    }

    @Override
    public void onActivityResult(int i, int i2, Intent intent) {
        if (!this.x.a(i, i2, intent)) {
            super.onActivityResult(i, i2, intent);
        }
    }

    @Override
    public void onBackPressed() {
        p().a();
    }

    @Override
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        Iterator it = this.y.iterator();
        while (it.hasNext()) {
            ((yt2) it.next()).accept(configuration);
        }
    }

    @Override
    public void onCreate(Bundle bundle) {
        this.e.g(bundle);
        dx2 dx2Var = this.b;
        dx2Var.getClass();
        dx2Var.c = this;
        Iterator it = ((CopyOnWriteArraySet) dx2Var.b).iterator();
        while (it.hasNext()) {
            ((sq2) it.next()).a();
        }
        super.onCreate(bundle);
        int i = hf9.b;
        ff9.b(this);
    }

    @Override
    public final boolean onCreatePanelMenu(int i, Menu menu) {
        if (i == 0) {
            super.onCreatePanelMenu(i, menu);
            getMenuInflater();
            Iterator it = ((CopyOnWriteArrayList) this.c.c).iterator();
            while (it.hasNext()) {
                ((fr4) it.next()).a.k();
            }
            return true;
        }
        return true;
    }

    @Override
    public boolean onMenuItemSelected(int i, MenuItem menuItem) {
        if (super.onMenuItemSelected(i, menuItem)) {
            return true;
        }
        if (i == 0) {
            Iterator it = ((CopyOnWriteArrayList) this.c.c).iterator();
            while (it.hasNext()) {
                if (((fr4) it.next()).a.p()) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public final void onMultiWindowModeChanged(boolean z, Configuration configuration) {
        this.I = true;
        try {
            super.onMultiWindowModeChanged(z, configuration);
            this.I = false;
            Iterator it = this.G.iterator();
            while (it.hasNext()) {
                configuration.getClass();
                ((yt2) it.next()).accept(new nl7(z));
            }
        } catch (Throwable th) {
            this.I = false;
            throw th;
        }
    }

    @Override
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        Iterator it = this.F.iterator();
        while (it.hasNext()) {
            ((yt2) it.next()).accept(intent);
        }
    }

    @Override
    public final void onPanelClosed(int i, Menu menu) {
        Iterator it = ((CopyOnWriteArrayList) this.c.c).iterator();
        while (it.hasNext()) {
            ((fr4) it.next()).a.q();
        }
        super.onPanelClosed(i, menu);
    }

    @Override
    public void onPictureInPictureModeChanged(boolean z, Configuration configuration) {
        this.J = true;
        try {
            super.onPictureInPictureModeChanged(z, configuration);
            this.J = false;
            Iterator it = this.H.iterator();
            while (it.hasNext()) {
                configuration.getClass();
                ((yt2) it.next()).accept(new ah8(z));
            }
        } catch (Throwable th) {
            this.J = false;
            throw th;
        }
    }

    @Override
    public final boolean onPreparePanel(int i, View view, Menu menu) {
        if (i == 0) {
            super.onPreparePanel(i, view, menu);
            Iterator it = ((CopyOnWriteArrayList) this.c.c).iterator();
            while (it.hasNext()) {
                ((fr4) it.next()).a.t();
            }
            return true;
        }
        return true;
    }

    @Override
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        if (!this.x.a(i, -1, new Intent().putExtra("androidx.activity.result.contract.extra.PERMISSIONS", strArr).putExtra("androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS", iArr))) {
            super.onRequestPermissionsResult(i, strArr, iArr);
        }
    }

    @Override
    public final Object onRetainNonConfigurationInstance() {
        wq2 wq2Var;
        qlc qlcVar = this.f;
        if (qlcVar == null && (wq2Var = (wq2) getLastNonConfigurationInstance()) != null) {
            qlcVar = wq2Var.a;
        }
        if (qlcVar == null) {
            return null;
        }
        ?? obj = new Object();
        obj.a = qlcVar;
        return obj;
    }

    @Override
    public void onSaveInstanceState(Bundle bundle) {
        p56 p56Var = this.d;
        if (p56Var != null) {
            p56Var.d("setCurrentState");
            p56Var.f(e56.c);
        }
        super.onSaveInstanceState(bundle);
        this.e.h(bundle);
    }

    @Override
    public final void onTrimMemory(int i) {
        super.onTrimMemory(i);
        Iterator it = this.E.iterator();
        while (it.hasNext()) {
            ((yt2) it.next()).accept(Integer.valueOf(i));
        }
    }

    public final yu7 p() {
        if (this.n == null) {
            this.n = new yu7(new p1(this, (byte) 18));
            this.d.a(new uq2(this, (byte) 3));
        }
        return this.n;
    }

    public final void r() {
        View decorView = getWindow().getDecorView();
        decorView.getClass();
        decorView.setTag(2131296731, this);
        View decorView2 = getWindow().getDecorView();
        decorView2.getClass();
        decorView2.setTag(2131296734, this);
        View decorView3 = getWindow().getDecorView();
        decorView3.getClass();
        decorView3.setTag(2131296733, this);
        View decorView4 = getWindow().getDecorView();
        decorView4.getClass();
        decorView4.setTag(2131296732, this);
        View decorView5 = getWindow().getDecorView();
        decorView5.getClass();
        decorView5.setTag(2131296624, this);
    }

    @Override
    public final void reportFullyDrawn() {
        try {
            if (h5f.b()) {
                h5f.a("reportFullyDrawn() for ComponentActivity");
            }
            super.reportFullyDrawn();
            qx qxVar = this.s;
            synchronized (qxVar.c) {
                qxVar.b = true;
                ArrayList arrayList = (ArrayList) qxVar.d;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((us4) obj).invoke();
                }
                ((ArrayList) qxVar.d).clear();
            }
        } finally {
            Trace.endSection();
        }
    }

    @Override
    public final void setContentView(int i) {
        r();
        this.r.a(getWindow().getDecorView());
        super.setContentView(i);
    }

    public final v9 t(r9 r9Var, t9 t9Var) {
        String str = "activity_rq#" + this.w.getAndIncrement();
        tq2 tq2Var = this.x;
        HashMap hashMap = tq2Var.c;
        p56 p56Var = this.d;
        if (p56Var.b.compareTo(e56.d) < 0) {
            tq2Var.d(str);
            x9 x9Var = (x9) hashMap.get(str);
            if (x9Var == null) {
                x9Var = new x9(p56Var);
            }
            u9 u9Var = new u9(tq2Var, str, r9Var, t9Var);
            x9Var.a.a(u9Var);
            x9Var.b.add(u9Var);
            hashMap.put(str, x9Var);
            return new v9(tq2Var, str, t9Var, (byte) 0);
        }
        StringBuilder sb = new StringBuilder("LifecycleOwner ");
        sb.append(this);
        e56 e56Var = p56Var.b;
        sb.append(" is attempting to register while current state is ");
        sb.append(e56Var);
        sb.append(". LifecycleOwners must call register before they are STARTED.");
        throw new IllegalStateException(sb.toString());
    }

    @Override
    public void setContentView(View view) {
        r();
        this.r.a(getWindow().getDecorView());
        super.setContentView(view);
    }

    @Override
    public final void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        r();
        this.r.a(getWindow().getDecorView());
        super.setContentView(view, layoutParams);
    }

    @Override
    public void onMultiWindowModeChanged(boolean z) {
        if (this.I) {
            return;
        }
        Iterator it = this.G.iterator();
        while (it.hasNext()) {
            ((yt2) it.next()).accept(new nl7(z));
        }
    }

    @Override
    public final void onPictureInPictureModeChanged(boolean z) {
        if (this.J) {
            return;
        }
        Iterator it = this.H.iterator();
        while (it.hasNext()) {
            ((yt2) it.next()).accept(new ah8(z));
        }
    }
}
