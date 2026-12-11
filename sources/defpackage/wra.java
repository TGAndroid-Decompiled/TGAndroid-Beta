package defpackage;

import android.util.Log;
import java.util.Map;
public final class wra {
    public final uia a;
    public final rha b;
    public final qha c;
    public final b0c d;
    public final v93 e;
    public final dw8 f;
    public final qz2 g;
    public gha h;
    public boolean i;
    public boolean j;
    public String k;

    public wra(uia uiaVar, rha rhaVar, qha qhaVar, b0c b0cVar, v93 v93Var, dw8 dw8Var, qz2 qz2Var) {
        uiaVar.getClass();
        rhaVar.getClass();
        qhaVar.getClass();
        b0cVar.getClass();
        v93Var.getClass();
        dw8Var.getClass();
        qz2Var.getClass();
        this.a = uiaVar;
        this.b = rhaVar;
        this.c = qhaVar;
        this.d = b0cVar;
        this.e = v93Var;
        this.f = dw8Var;
        this.g = qz2Var;
        this.k = "";
        q3e.b(nne.a(qz2Var), new sra(this, null, (byte) 0));
    }

    public final void a() {
        this.i = false;
        if (this.h == null) {
            Log.d("FirebaseSessions", "App backgrounded, but local SessionData not initialized");
            return;
        }
        Log.d("FirebaseSessions", "App backgrounded on " + this.f.a());
        q3e.b(nne.a(this.g), new sra(this, null, (byte) 1));
    }

    public final void b() {
        this.i = true;
        gha ghaVar = this.h;
        if (ghaVar == null) {
            this.j = true;
            Log.d("FirebaseSessions", "App foregrounded, but local SessionData not initialized");
        } else if (ghaVar != null) {
            Log.d("FirebaseSessions", "App foregrounded on " + this.f.a());
            if (!d(ghaVar) && !c(ghaVar)) {
                return;
            }
            q3e.b(nne.a(this.g), new om4(this, ghaVar, null, (byte) 1));
        } else {
            fx5.e("localSessionData");
            throw null;
        }
    }

    public final boolean c(gha ghaVar) {
        Map map = ghaVar.c;
        boolean z = true;
        dw8 dw8Var = this.f;
        if (map != null) {
            dw8Var.getClass();
            bw8 bw8Var = (bw8) map.get(dw8Var.a());
            if (bw8Var != null && bw8Var.a == dw8Var.c && fx5.a(bw8Var.b, (String) dw8Var.d.getValue())) {
                z = false;
            }
            if (z) {
                Log.d("FirebaseSessions", "Process " + dw8Var.a() + " is stale");
            }
            return z;
        }
        Log.d("FirebaseSessions", "No process data for " + dw8Var.a());
        return true;
    }

    public final boolean d(defpackage.gha r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wra.d(gha):boolean");
    }

    public final java.lang.Object e(java.lang.String r6, defpackage.tra r7, defpackage.dz2 r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wra.e(java.lang.String, tra, dz2):java.lang.Object");
    }
}
