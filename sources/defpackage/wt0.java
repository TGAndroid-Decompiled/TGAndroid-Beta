package defpackage;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.RectF;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.TwoStepVerificationActivity;
import org.webrtc.AudioTrack;
import org.webrtc.MediaStream;
import org.webrtc.NativeLifecycleLock;
public final class wt0 implements def, lf3, te, NativeLifecycleLock.NativePointerCallable, gb9, uf7, aw9, ujb {
    public final byte a;
    public final long b;
    public final Object c;
    public final Object d;

    public wt0(Object obj, long j, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
        this.d = obj2;
    }

    @Override
    public final void a(boolean z, jqb jqbVar, String str) {
        pm.h3(new bu0((fw8) this.c, this.b, jqbVar, str, z, (jl3) this.d));
    }

    @Override
    public final Object apply(Object obj) {
        boolean z;
        String str = (String) this.c;
        SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
        byte b = ((ci6) this.d).a;
        Cursor rawQuery = sQLiteDatabase.rawQuery("SELECT 1 FROM log_event_dropped WHERE log_source = ? AND reason = ?", new String[]{str, Integer.toString(b)});
        try {
            if (rawQuery.getCount() > 0) {
                z = true;
            } else {
                z = false;
            }
            rawQuery.close();
            long j = this.b;
            if (!z) {
                ContentValues contentValues = new ContentValues();
                contentValues.put("log_source", str);
                contentValues.put("reason", Integer.valueOf(b));
                contentValues.put("events_dropped_count", Long.valueOf(j));
                sQLiteDatabase.insert("log_event_dropped", null, contentValues);
                return null;
            }
            sQLiteDatabase.execSQL(qp8.n(j, "UPDATE log_event_dropped SET events_dropped_count = events_dropped_count + ", " WHERE log_source = ? AND reason = ?"), new String[]{str, Integer.toString(b)});
            return null;
        } catch (Throwable th) {
            rawQuery.close();
            throw th;
        }
    }

    @Override
    public final Object call(long j) {
        Boolean lambda$addTrack$0;
        lambda$addTrack$0 = ((MediaStream) this.c).lambda$addTrack$0(this.b, (AudioTrack) this.d, j);
        return lambda$addTrack$0;
    }

    @Override
    public final void e(float f, float f2, int i, View view) {
        ProfileActivity profileActivity = (ProfileActivity) this.c;
        Context context = (Context) this.d;
        RectF rectF = ProfileActivity.o7;
        profileActivity.U2(context, this.b, view, i, f, f2);
    }

    @Override
    public final void f(t0c t0cVar) {
        ((gu0) this.c).w0(true, this.b, t0cVar, (TwoStepVerificationActivity) this.d);
    }

    @Override
    public final void g(x19 x19Var) {
        ((hz2) x19Var.get()).d((String) this.c, this.b, (lc0) this.d);
    }

    @Override
    public final Object l() {
        yb0 yb0Var = (yb0) this.c;
        cw9 cw9Var = (cw9) yb0Var.c;
        long a = ((wj2) yb0Var.g).a() + this.b;
        cw9Var.getClass();
        cw9Var.d(new g02(a, (qc0) this.d));
        return null;
    }

    @Override
    public final void q(bf bfVar, int i) {
        byte b = this.a;
        int i2 = 0;
        long j = this.b;
        Object obj = this.d;
        Object obj2 = this.c;
        switch (b) {
            case 2:
                g23 g23Var = (g23) obj2;
                k61 k61Var = (k61) obj;
                if (!k61Var.U) {
                    k61Var.setLoading(true);
                    ?? tLMethod = new TLMethod();
                    tLMethod.peer = gg7.w1(g23Var.a).n1(j);
                    tLMethod.revoke = true;
                    ConnectionsManager.getInstance(g23Var.a).sendRequest(tLMethod, new e23(g23Var, k61Var, (byte) 0));
                    return;
                }
                return;
            case 3:
                e eVar = (e) obj2;
                TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                bo1 bo1Var = new bo1(eVar, this.b, twoStepVerificationActivity, (xt0) obj, (byte) 3);
                twoStepVerificationActivity.c0 = (byte) 1;
                twoStepVerificationActivity.e0 = bo1Var;
                twoStepVerificationActivity.E0(new i65(eVar, twoStepVerificationActivity, (byte) 0));
                return;
            case 4:
                rd5 rd5Var = (rd5) obj2;
                e eVar2 = (e) rd5Var.a2.O().getFragmentStack().get(rd5Var.a2.O().getFragmentStack().size() - 1);
                gg7.w1(rd5Var.m1.a).k(rd5Var.V0(), (s8d) obj, null, eVar2, false, new uu(rd5Var, j, (byte) 16), null);
                return;
            case 9:
                zxa zxaVar = (zxa) obj2;
                t11 h = bfVar.h(-1, true, true);
                h.d();
                ?? tLMethod2 = new TLMethod();
                tLMethod2.stargift = (y5c) obj;
                ConnectionsManager.getInstance(zxaVar.a).sendRequest(tLMethod2, new ec7(zxaVar, h, this.b, (byte) 16));
                return;
            default:
                ncb ncbVar = (ncb) obj2;
                ArrayList arrayList = (ArrayList) obj;
                ncbVar.d.put(Long.valueOf(j), arrayList);
                int size = arrayList.size();
                while (i2 < size) {
                    Object obj3 = arrayList.get(i2);
                    i2++;
                    ncbVar.b.k(((Long) obj3).longValue(), Boolean.TRUE);
                }
                ncbVar.j(true);
                ncbVar.f(true);
                ncbVar.g(true);
                bfVar.dismiss();
                ncbVar.y.P = true;
                return;
        }
    }

    @Override
    public final boolean u(View view) {
        return false;
    }

    public wt0(Object obj, Object obj2, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
    }

    @Override
    public final void o(View view, float f, float f2) {
    }
}
