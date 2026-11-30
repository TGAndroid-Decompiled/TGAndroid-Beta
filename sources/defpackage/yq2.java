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
public abstract class yq2 extends xq2 implements jkc, nf5, ew9 {
    public final CopyOnWriteArrayList E;
    public final CopyOnWriteArrayList F;
    public final CopyOnWriteArrayList G;
    public final CopyOnWriteArrayList H;
    public boolean I;
    public boolean J;
    public final bx2 b;
    public final zm3 c;
    public final m46 d;
    public final qx e;
    public ikc f;
    public fw9 h;
    public qt7 n;
    public final wq2 r;
    public final qx s;
    public final AtomicInteger w;
    public final sq2 x;
    public final CopyOnWriteArrayList y;

    public yq2() {
        bx2 bx2Var = new bx2();
        this.b = bx2Var;
        this.c = new zm3(new ee2(this, (byte) 9));
        m46 m46Var = new m46(this);
        this.d = m46Var;
        qx qxVar = new qx(this);
        this.e = qxVar;
        this.n = null;
        wq2 wq2Var = new wq2(this);
        this.r = wq2Var;
        this.s = new qx(wq2Var, new pq2(this, (byte) 0));
        this.w = new AtomicInteger();
        this.x = new sq2(this);
        this.y = new CopyOnWriteArrayList();
        this.E = new CopyOnWriteArrayList();
        this.F = new CopyOnWriteArrayList();
        this.G = new CopyOnWriteArrayList();
        this.H = new CopyOnWriteArrayList();
        this.I = false;
        this.J = false;
        m46Var.a(new tq2(this, (byte) 0));
        m46Var.a(new tq2(this, (byte) 1));
        m46Var.a(new tq2(this, (byte) 2));
        qxVar.f();
        ckd.b(this);
        if (Build.VERSION.SDK_INT <= 23) {
            tq2 tq2Var = new tq2();
            tq2Var.b = this;
            m46Var.a(tq2Var);
        }
        ((oo) qxVar.d).f("android:support:activity-result", new qq2(this, (byte) 0));
        rq2 rq2Var = new rq2(this, (byte) 0);
        if (((yq2) bx2Var.c) != null) {
            rq2Var.a();
        }
        ((CopyOnWriteArraySet) bx2Var.b).add(rq2Var);
    }

    public static void n(yq2 yq2Var) {
        super.onBackPressed();
    }

    @Override
    public final void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        r();
        this.r.a(getWindow().getDecorView());
        super.addContentView(view, layoutParams);
    }

    @Override
    public final hkc c() {
        Bundle bundle;
        fw9 fw9Var = this.h;
        if (fw9Var == null) {
            Application application = getApplication();
            if (getIntent() != null) {
                bundle = getIntent().getExtras();
            } else {
                bundle = null;
            }
            fw9Var = new fw9(application, this, bundle);
            this.h = fw9Var;
        }
        return fw9Var;
    }

    @Override
    public final yk7 d() {
        yk7 yk7Var = new yk7();
        LinkedHashMap linkedHashMap = (LinkedHashMap) yk7Var.a;
        if (getApplication() != null) {
            linkedHashMap.put(gkc.I, getApplication());
        }
        linkedHashMap.put(ckd.a, this);
        linkedHashMap.put(ckd.b, this);
        if (getIntent() != null && getIntent().getExtras() != null) {
            linkedHashMap.put(ckd.c, getIntent().getExtras());
        }
        return yk7Var;
    }

    @Override
    public final ikc f() {
        if (getApplication() != null) {
            ikc ikcVar = this.f;
            if (ikcVar == null) {
                vq2 vq2Var = (vq2) getLastNonConfigurationInstance();
                if (vq2Var != null) {
                    this.f = vq2Var.a;
                }
                ikc ikcVar2 = this.f;
                if (ikcVar2 == null) {
                    ikc ikcVar3 = new ikc();
                    this.f = ikcVar3;
                    return ikcVar3;
                }
                return ikcVar2;
            }
            return ikcVar;
        }
        wtb.i("Your activity is not yet attached to the Application instance. You can't request ViewModel before onCreate call.");
        return null;
    }

    @Override
    public final oo g() {
        return (oo) this.e.d;
    }

    @Override
    public final m46 m() {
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
        bx2 bx2Var = this.b;
        bx2Var.getClass();
        bx2Var.c = this;
        Iterator it = ((CopyOnWriteArraySet) bx2Var.b).iterator();
        while (it.hasNext()) {
            ((rq2) it.next()).a();
        }
        super.onCreate(bundle);
        int i = ae9.b;
        yd9.b(this);
    }

    @Override
    public final boolean onCreatePanelMenu(int i, Menu menu) {
        if (i == 0) {
            super.onCreatePanelMenu(i, menu);
            getMenuInflater();
            Iterator it = ((CopyOnWriteArrayList) this.c.c).iterator();
            while (it.hasNext()) {
                ((ar4) it.next()).a.k();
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
                if (((ar4) it.next()).a.p()) {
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
                ((yt2) it.next()).accept(new lk7(z));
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
            ((ar4) it.next()).a.q();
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
                ((yt2) it.next()).accept(new sf8(z));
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
                ((ar4) it.next()).a.t();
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
        vq2 vq2Var;
        ikc ikcVar = this.f;
        if (ikcVar == null && (vq2Var = (vq2) getLastNonConfigurationInstance()) != null) {
            ikcVar = vq2Var.a;
        }
        if (ikcVar == null) {
            return null;
        }
        ?? obj = new Object();
        obj.a = ikcVar;
        return obj;
    }

    @Override
    public void onSaveInstanceState(Bundle bundle) {
        m46 m46Var = this.d;
        if (m46Var != null) {
            m46Var.d("setCurrentState");
            m46Var.f(b46.c);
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

    public final qt7 p() {
        if (this.n == null) {
            this.n = new qt7(new p1(this, (byte) 18));
            this.d.a(new tq2(this, (byte) 3));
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
            if (o3f.b()) {
                o3f.a("reportFullyDrawn() for ComponentActivity");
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
                    ((ps4) obj).invoke();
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

    public final u9 t(r9 r9Var, s9 s9Var) {
        String str = "activity_rq#" + this.w.getAndIncrement();
        sq2 sq2Var = this.x;
        HashMap hashMap = sq2Var.c;
        m46 m46Var = this.d;
        if (m46Var.b.compareTo(b46.d) < 0) {
            sq2Var.d(str);
            w9 w9Var = (w9) hashMap.get(str);
            if (w9Var == null) {
                w9Var = new w9(m46Var);
            }
            t9 t9Var = new t9(sq2Var, str, r9Var, s9Var);
            w9Var.a.a(t9Var);
            w9Var.b.add(t9Var);
            hashMap.put(str, w9Var);
            return new u9(sq2Var, str, s9Var, (byte) 0);
        }
        StringBuilder sb = new StringBuilder("LifecycleOwner ");
        sb.append(this);
        b46 b46Var = m46Var.b;
        sb.append(" is attempting to register while current state is ");
        sb.append(b46Var);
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
            ((yt2) it.next()).accept(new lk7(z));
        }
    }

    @Override
    public final void onPictureInPictureModeChanged(boolean z) {
        if (this.J) {
            return;
        }
        Iterator it = this.H.iterator();
        while (it.hasNext()) {
            ((yt2) it.next()).accept(new sf8(z));
        }
    }
}
