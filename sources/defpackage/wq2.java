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
public abstract class wq2 extends vq2 implements sqf, di5, xx9 {
    public final CopyOnWriteArrayList H;
    public final CopyOnWriteArrayList I;
    public final CopyOnWriteArrayList J;
    public final CopyOnWriteArrayList K;
    public boolean L;
    public boolean M;
    public final ax2 b;
    public final c27 c;
    public final y66 d;
    public final yy e;
    public rqf f;
    public yx9 h;
    public tx7 n;
    public final uq2 r;
    public final yy s;
    public final AtomicInteger w;
    public final qq2 x;
    public final CopyOnWriteArrayList y;

    public wq2() {
        ax2 ax2Var = new ax2();
        this.b = ax2Var;
        this.c = new c27(new p92(this, (byte) 13));
        y66 y66Var = new y66(this);
        this.d = y66Var;
        yy yyVar = new yy(this);
        this.e = yyVar;
        this.n = null;
        uq2 uq2Var = new uq2(this);
        this.r = uq2Var;
        this.s = new yy(uq2Var, new nq2(this, (byte) 0));
        this.w = new AtomicInteger();
        this.x = new qq2(this);
        this.y = new CopyOnWriteArrayList();
        this.H = new CopyOnWriteArrayList();
        this.I = new CopyOnWriteArrayList();
        this.J = new CopyOnWriteArrayList();
        this.K = new CopyOnWriteArrayList();
        this.L = false;
        this.M = false;
        y66Var.a(new rq2(this, (byte) 0));
        y66Var.a(new rq2(this, (byte) 1));
        y66Var.a(new rq2(this, (byte) 2));
        yyVar.f();
        pqg.b(this);
        if (Build.VERSION.SDK_INT <= 23) {
            rq2 rq2Var = new rq2();
            rq2Var.b = this;
            y66Var.a(rq2Var);
        }
        ((cq) yyVar.d).f("android:support:activity-result", new oq2(this, (byte) 0));
        pq2 pq2Var = new pq2(this, (byte) 0);
        if (((wq2) ax2Var.c) != null) {
            pq2Var.a();
        }
        ((CopyOnWriteArraySet) ax2Var.b).add(pq2Var);
    }

    @Override
    public final void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        q();
        this.r.a(getWindow().getDecorView());
        super.addContentView(view, layoutParams);
    }

    @Override
    public final oqf c() {
        Bundle bundle;
        yx9 yx9Var = this.h;
        if (yx9Var == null) {
            Application application = getApplication();
            if (getIntent() != null) {
                bundle = getIntent().getExtras();
            } else {
                bundle = null;
            }
            yx9Var = new yx9(application, this, bundle);
            this.h = yx9Var;
        }
        return yx9Var;
    }

    @Override
    public final fn7 d() {
        fn7 fn7Var = new fn7();
        LinkedHashMap linkedHashMap = (LinkedHashMap) fn7Var.a;
        if (getApplication() != null) {
            linkedHashMap.put(nqf.e, getApplication());
        }
        linkedHashMap.put(pqg.a, this);
        linkedHashMap.put(pqg.b, this);
        if (getIntent() != null && getIntent().getExtras() != null) {
            linkedHashMap.put(pqg.c, getIntent().getExtras());
        }
        return fn7Var;
    }

    @Override
    public final rqf f() {
        if (getApplication() != null) {
            rqf rqfVar = this.f;
            if (rqfVar == null) {
                tq2 tq2Var = (tq2) getLastNonConfigurationInstance();
                if (tq2Var != null) {
                    this.f = tq2Var.a;
                }
                rqf rqfVar2 = this.f;
                if (rqfVar2 == null) {
                    rqf rqfVar3 = new rqf();
                    this.f = rqfVar3;
                    return rqfVar3;
                }
                return rqfVar2;
            }
            return rqfVar;
        }
        une.b("Your activity is not yet attached to the Application instance. You can't request ViewModel before onCreate call.");
        return null;
    }

    @Override
    public final cq g() {
        return (cq) this.e.d;
    }

    @Override
    public final y66 m() {
        return this.d;
    }

    public final void o(au2 au2Var) {
        this.y.add(au2Var);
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
            ((au2) it.next()).accept(configuration);
        }
    }

    @Override
    public void onCreate(Bundle bundle) {
        this.e.g(bundle);
        ax2 ax2Var = this.b;
        ax2Var.getClass();
        ax2Var.c = this;
        Iterator it = ((CopyOnWriteArraySet) ax2Var.b).iterator();
        while (it.hasNext()) {
            ((pq2) it.next()).a();
        }
        super.onCreate(bundle);
        int i = eg9.b;
        cg9.b(this);
    }

    @Override
    public final boolean onCreatePanelMenu(int i, Menu menu) {
        if (i == 0) {
            super.onCreatePanelMenu(i, menu);
            getMenuInflater();
            Iterator it = ((CopyOnWriteArrayList) this.c.c).iterator();
            while (it.hasNext()) {
                ((hs4) it.next()).a.k();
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
                if (((hs4) it.next()).a.p()) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public final void onMultiWindowModeChanged(boolean z, Configuration configuration) {
        this.L = true;
        try {
            super.onMultiWindowModeChanged(z, configuration);
            this.L = false;
            Iterator it = this.J.iterator();
            while (it.hasNext()) {
                configuration.getClass();
                ((au2) it.next()).accept(new nm7(z));
            }
        } catch (Throwable th) {
            this.L = false;
            throw th;
        }
    }

    @Override
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        Iterator it = this.I.iterator();
        while (it.hasNext()) {
            ((au2) it.next()).accept(intent);
        }
    }

    @Override
    public final void onPanelClosed(int i, Menu menu) {
        Iterator it = ((CopyOnWriteArrayList) this.c.c).iterator();
        while (it.hasNext()) {
            ((hs4) it.next()).a.q();
        }
        super.onPanelClosed(i, menu);
    }

    @Override
    public void onPictureInPictureModeChanged(boolean z, Configuration configuration) {
        this.M = true;
        try {
            super.onPictureInPictureModeChanged(z, configuration);
            this.M = false;
            Iterator it = this.K.iterator();
            while (it.hasNext()) {
                configuration.getClass();
                ((au2) it.next()).accept(new aj8(z));
            }
        } catch (Throwable th) {
            this.M = false;
            throw th;
        }
    }

    @Override
    public final boolean onPreparePanel(int i, View view, Menu menu) {
        if (i == 0) {
            super.onPreparePanel(i, view, menu);
            Iterator it = ((CopyOnWriteArrayList) this.c.c).iterator();
            while (it.hasNext()) {
                ((hs4) it.next()).a.t();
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
        tq2 tq2Var;
        rqf rqfVar = this.f;
        if (rqfVar == null && (tq2Var = (tq2) getLastNonConfigurationInstance()) != null) {
            rqfVar = tq2Var.a;
        }
        if (rqfVar == null) {
            return null;
        }
        ?? obj = new Object();
        obj.a = rqfVar;
        return obj;
    }

    @Override
    public void onSaveInstanceState(Bundle bundle) {
        y66 y66Var = this.d;
        if (y66Var != null) {
            y66Var.d("setCurrentState");
            y66Var.f(n66.c);
        }
        super.onSaveInstanceState(bundle);
        this.e.h(bundle);
    }

    @Override
    public final void onTrimMemory(int i) {
        super.onTrimMemory(i);
        Iterator it = this.H.iterator();
        while (it.hasNext()) {
            ((au2) it.next()).accept(Integer.valueOf(i));
        }
    }

    public final tx7 p() {
        if (this.n == null) {
            this.n = new tx7(new o1(this, (byte) 22));
            this.d.a(new rq2(this, (byte) 3));
        }
        return this.n;
    }

    public final void q() {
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

    public final y9 r(u9 u9Var, w9 w9Var) {
        String str = "activity_rq#" + this.w.getAndIncrement();
        qq2 qq2Var = this.x;
        HashMap hashMap = qq2Var.c;
        y66 y66Var = this.d;
        if (y66Var.b.compareTo(n66.d) < 0) {
            qq2Var.d(str);
            aa aaVar = (aa) hashMap.get(str);
            if (aaVar == null) {
                aaVar = new aa(y66Var);
            }
            x9 x9Var = new x9(qq2Var, str, u9Var, w9Var);
            aaVar.a.a(x9Var);
            aaVar.b.add(x9Var);
            hashMap.put(str, aaVar);
            return new y9(qq2Var, str, w9Var, (byte) 0);
        }
        StringBuilder sb = new StringBuilder("LifecycleOwner ");
        sb.append(this);
        n66 n66Var = y66Var.b;
        sb.append(" is attempting to register while current state is ");
        sb.append(n66Var);
        sb.append(". LifecycleOwners must call register before they are STARTED.");
        throw new IllegalStateException(sb.toString());
    }

    @Override
    public final void reportFullyDrawn() {
        try {
            if (pdi.b()) {
                pdi.a("reportFullyDrawn() for ComponentActivity");
            }
            super.reportFullyDrawn();
            yy yyVar = this.s;
            synchronized (yyVar.c) {
                yyVar.b = true;
                ArrayList arrayList = (ArrayList) yyVar.d;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((fu4) obj).invoke();
                }
                ((ArrayList) yyVar.d).clear();
            }
        } finally {
            Trace.endSection();
        }
    }

    @Override
    public final void setContentView(int i) {
        q();
        this.r.a(getWindow().getDecorView());
        super.setContentView(i);
    }

    @Override
    public void setContentView(View view) {
        q();
        this.r.a(getWindow().getDecorView());
        super.setContentView(view);
    }

    @Override
    public final void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        q();
        this.r.a(getWindow().getDecorView());
        super.setContentView(view, layoutParams);
    }

    @Override
    public void onMultiWindowModeChanged(boolean z) {
        if (this.L) {
            return;
        }
        Iterator it = this.J.iterator();
        while (it.hasNext()) {
            ((au2) it.next()).accept(new nm7(z));
        }
    }

    @Override
    public final void onPictureInPictureModeChanged(boolean z) {
        if (this.M) {
            return;
        }
        Iterator it = this.K.iterator();
        while (it.hasNext()) {
            ((au2) it.next()).accept(new aj8(z));
        }
    }
}
