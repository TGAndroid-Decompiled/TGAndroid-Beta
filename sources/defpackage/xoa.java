package defpackage;

import android.util.Log;
import java.util.Map;
public final class xoa {
    public final yfa a;
    public final wea b;
    public final vea c;
    public final uwb d;
    public final u83 e;
    public final ct8 f;
    public final qy2 g;
    public lea h;
    public boolean i;
    public boolean j;
    public String k;

    public xoa(yfa yfaVar, wea weaVar, vea veaVar, uwb uwbVar, u83 u83Var, ct8 ct8Var, qy2 qy2Var) {
        yfaVar.getClass();
        weaVar.getClass();
        veaVar.getClass();
        uwbVar.getClass();
        u83Var.getClass();
        ct8Var.getClass();
        qy2Var.getClass();
        this.a = yfaVar;
        this.b = weaVar;
        this.c = veaVar;
        this.d = uwbVar;
        this.e = u83Var;
        this.f = ct8Var;
        this.g = qy2Var;
        this.k = "";
        j0e.b(ike.a(qy2Var), new toa(this, null, (byte) 0));
    }

    public final void a() {
        this.i = false;
        if (this.h == null) {
            Log.d("FirebaseSessions", "App backgrounded, but local SessionData not initialized");
            return;
        }
        Log.d("FirebaseSessions", "App backgrounded on " + this.f.a());
        j0e.b(ike.a(this.g), new toa(this, null, (byte) 1));
    }

    public final void b() {
        this.i = true;
        lea leaVar = this.h;
        if (leaVar == null) {
            this.j = true;
            Log.d("FirebaseSessions", "App foregrounded, but local SessionData not initialized");
        } else if (leaVar != null) {
            Log.d("FirebaseSessions", "App foregrounded on " + this.f.a());
            if (!d(leaVar) && !c(leaVar)) {
                return;
            }
            j0e.b(ike.a(this.g), new el4(this, leaVar, null, (byte) 1));
        } else {
            vu5.e("localSessionData");
            throw null;
        }
    }

    public final boolean c(lea leaVar) {
        Map map = leaVar.c;
        boolean z = true;
        ct8 ct8Var = this.f;
        if (map != null) {
            ct8Var.getClass();
            at8 at8Var = (at8) map.get(ct8Var.a());
            if (at8Var != null && at8Var.a == ct8Var.c && vu5.a(at8Var.b, (String) ct8Var.d.getValue())) {
                z = false;
            }
            if (z) {
                Log.d("FirebaseSessions", "Process " + ct8Var.a() + " is stale");
            }
            return z;
        }
        Log.d("FirebaseSessions", "No process data for " + ct8Var.a());
        return true;
    }

    public final boolean d(defpackage.lea r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xoa.d(lea):boolean");
    }

    public final java.lang.Object e(java.lang.String r6, defpackage.uoa r7, defpackage.dy2 r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xoa.e(java.lang.String, uoa, dy2):java.lang.Object");
    }
}
