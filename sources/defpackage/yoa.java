package defpackage;

import android.util.Log;
import java.util.Map;
public final class yoa {
    public final zfa a;
    public final xea b;
    public final wea c;
    public final wwb d;
    public final u83 e;
    public final dt8 f;
    public final qy2 g;
    public mea h;
    public boolean i;
    public boolean j;
    public String k;

    public yoa(zfa zfaVar, xea xeaVar, wea weaVar, wwb wwbVar, u83 u83Var, dt8 dt8Var, qy2 qy2Var) {
        zfaVar.getClass();
        xeaVar.getClass();
        weaVar.getClass();
        wwbVar.getClass();
        u83Var.getClass();
        dt8Var.getClass();
        qy2Var.getClass();
        this.a = zfaVar;
        this.b = xeaVar;
        this.c = weaVar;
        this.d = wwbVar;
        this.e = u83Var;
        this.f = dt8Var;
        this.g = qy2Var;
        this.k = "";
        k0e.b(jke.a(qy2Var), new uoa(this, null, (byte) 0));
    }

    public final void a() {
        this.i = false;
        if (this.h == null) {
            Log.d("FirebaseSessions", "App backgrounded, but local SessionData not initialized");
            return;
        }
        Log.d("FirebaseSessions", "App backgrounded on " + this.f.a());
        k0e.b(jke.a(this.g), new uoa(this, null, (byte) 1));
    }

    public final void b() {
        this.i = true;
        mea meaVar = this.h;
        if (meaVar == null) {
            this.j = true;
            Log.d("FirebaseSessions", "App foregrounded, but local SessionData not initialized");
        } else if (meaVar != null) {
            Log.d("FirebaseSessions", "App foregrounded on " + this.f.a());
            if (!d(meaVar) && !c(meaVar)) {
                return;
            }
            k0e.b(jke.a(this.g), new el4(this, meaVar, null, (byte) 1));
        } else {
            uu5.e("localSessionData");
            throw null;
        }
    }

    public final boolean c(mea meaVar) {
        Map map = meaVar.c;
        boolean z = true;
        dt8 dt8Var = this.f;
        if (map != null) {
            dt8Var.getClass();
            bt8 bt8Var = (bt8) map.get(dt8Var.a());
            if (bt8Var != null && bt8Var.a == dt8Var.c && uu5.a(bt8Var.b, (String) dt8Var.d.getValue())) {
                z = false;
            }
            if (z) {
                Log.d("FirebaseSessions", "Process " + dt8Var.a() + " is stale");
            }
            return z;
        }
        Log.d("FirebaseSessions", "No process data for " + dt8Var.a());
        return true;
    }

    public final boolean d(defpackage.mea r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yoa.d(mea):boolean");
    }

    public final java.lang.Object e(java.lang.String r6, defpackage.voa r7, defpackage.dy2 r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yoa.e(java.lang.String, voa, dy2):java.lang.Object");
    }
}
