package defpackage;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.RectF;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.TwoStepVerificationActivity;
import org.webrtc.AudioTrack;
import org.webrtc.MediaStream;
import org.webrtc.NativeLifecycleLock;
public final class yt0 implements chc, mg3, vd, NativeLifecycleLock.NativePointerCallable, pf9, vi7, v0a, mqb {
    public final byte a;
    public final long b;
    public final Object c;
    public final Object d;

    public yt0(Object obj, long j, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
        this.d = obj2;
    }

    @Override
    public final void a(boolean z, TLRPC.TL_chatAdminRights tL_chatAdminRights, String str) {
        bm.f3(new du0((a09) this.c, this.b, tL_chatAdminRights, str, z, (nm3) this.d));
    }

    @Override
    public final Object apply(Object obj) {
        boolean z;
        String str = (String) this.c;
        SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
        byte b = ((tk6) this.d).a;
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
            sQLiteDatabase.execSQL(zs8.n(j, "UPDATE log_event_dropped SET events_dropped_count = events_dropped_count + ", " WHERE log_source = ? AND reason = ?"), new String[]{str, Integer.toString(b)});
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
    public final void d(x59 x59Var) {
        ((q13) x59Var.get()).d((String) this.c, this.b, (xb0) this.d);
    }

    @Override
    public final void g(float f, float f2, int i, View view) {
        ProfileActivity profileActivity = (ProfileActivity) this.c;
        Context context = (Context) this.d;
        RectF rectF = ProfileActivity.s7;
        profileActivity.J2(context, this.b, view, i, f, f2);
    }

    @Override
    public final void h(TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP) {
        ((ju0) this.c).q0(true, this.b, tL_inputCheckPasswordSRP, (TwoStepVerificationActivity) this.d);
    }

    @Override
    public final Object m() {
        kb0 kb0Var = (kb0) this.c;
        x0a x0aVar = (x0a) kb0Var.c;
        long c = ((zl2) kb0Var.g).c() + this.b;
        x0aVar.getClass();
        x0aVar.c(new m12(c, (cc0) this.d));
        return null;
    }

    @Override
    public final void o(de deVar, int i) {
        byte b = this.a;
        int i2 = 0;
        long j = this.b;
        Object obj = this.d;
        Object obj2 = this.c;
        switch (b) {
            case 2:
                r43 r43Var = (r43) obj2;
                o61 o61Var = (o61) obj;
                if (!o61Var.R) {
                    o61Var.setLoading(true);
                    TL_phone.getGroupCallStreamRtmpUrl getgroupcallstreamrtmpurl = new TL_phone.getGroupCallStreamRtmpUrl();
                    getgroupcallstreamrtmpurl.peer = ij7.s1(r43Var.a).j1(j);
                    getgroupcallstreamrtmpurl.revoke = true;
                    ConnectionsManager.getInstance(r43Var.a).sendRequest(getgroupcallstreamrtmpurl, new p43(r43Var, o61Var, (byte) 0));
                    return;
                }
                return;
            case 3:
                e eVar = (e) obj2;
                TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                fp1 fp1Var = new fp1(eVar, this.b, twoStepVerificationActivity, (zt0) obj, (byte) 3);
                twoStepVerificationActivity.Z = (byte) 1;
                twoStepVerificationActivity.b0 = fp1Var;
                twoStepVerificationActivity.y0(new i75(eVar, twoStepVerificationActivity, (byte) 0));
                return;
            case 4:
                sf5 sf5Var = (sf5) obj2;
                e eVar2 = (e) sf5Var.X1.N().getFragmentStack().get(sf5Var.X1.N().getFragmentStack().size() - 1);
                ij7.s1(sf5Var.j1.a).k(sf5Var.U0(), (TLRPC.User) obj, null, eVar2, false, new hu(sf5Var, j, (byte) 16), null);
                return;
            case 9:
                p4b p4bVar = (p4b) obj2;
                u11 h = deVar.h(-1, true, true);
                h.d();
                TL_stars.deleteStarGift deletestargift = new TL_stars.deleteStarGift();
                deletestargift.stargift = (TL_stars.InputSavedStarGift) obj;
                ConnectionsManager.getInstance(p4bVar.a).sendRequest(deletestargift, new af7(p4bVar, h, this.b, (byte) 16));
                return;
            default:
                ljb ljbVar = (ljb) obj2;
                ArrayList arrayList = (ArrayList) obj;
                ljbVar.d.put(Long.valueOf(j), arrayList);
                int size = arrayList.size();
                while (i2 < size) {
                    Object obj3 = arrayList.get(i2);
                    i2++;
                    ljbVar.b.k(((Long) obj3).longValue(), Boolean.TRUE);
                }
                ljbVar.j(true);
                ljbVar.f(true);
                ljbVar.g(true);
                deVar.dismiss();
                ljbVar.y.M = true;
                return;
        }
    }

    @Override
    public final boolean z(View view) {
        return false;
    }

    public yt0(Object obj, Object obj2, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
    }

    @Override
    public final void l(View view, float f, float f2) {
    }
}
