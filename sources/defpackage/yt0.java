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
public final class yt0 implements jfc, zf3, ud, NativeLifecycleLock.NativePointerCallable, ne9, yh7, pz9, bpb {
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
        am.f3(new du0((zy8) this.c, this.b, tL_chatAdminRights, str, z, (am3) this.d));
    }

    @Override
    public final Object apply(Object obj) {
        boolean z;
        String str = (String) this.c;
        SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
        byte b = ((xj6) this.d).a;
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
            sQLiteDatabase.execSQL(zr8.n(j, "UPDATE log_event_dropped SET events_dropped_count = events_dropped_count + ", " WHERE log_source = ? AND reason = ?"), new String[]{str, Integer.toString(b)});
            return null;
        } catch (Throwable th) {
            rawQuery.close();
            throw th;
        }
    }

    @Override
    public final void c(float f, float f2, int i, View view) {
        ProfileActivity profileActivity = (ProfileActivity) this.c;
        Context context = (Context) this.d;
        RectF rectF = ProfileActivity.s7;
        profileActivity.J2(context, this.b, view, i, f, f2);
    }

    @Override
    public final Object call(long j) {
        Boolean lambda$addTrack$0;
        lambda$addTrack$0 = ((MediaStream) this.c).lambda$addTrack$0(this.b, (AudioTrack) this.d, j);
        return lambda$addTrack$0;
    }

    @Override
    public final void e(v49 v49Var) {
        ((e13) v49Var.get()).d((String) this.c, this.b, (wb0) this.d);
    }

    @Override
    public final void h(TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP) {
        ((ju0) this.c).q0(true, this.b, tL_inputCheckPasswordSRP, (TwoStepVerificationActivity) this.d);
    }

    @Override
    public final Object j() {
        jb0 jb0Var = (jb0) this.c;
        rz9 rz9Var = (rz9) jb0Var.c;
        long d = ((nl2) jb0Var.g).d() + this.b;
        rz9Var.getClass();
        rz9Var.c(new m12(d, (bc0) this.d));
        return null;
    }

    @Override
    public final boolean o0(View view) {
        return false;
    }

    @Override
    public final void p(ce ceVar, int i) {
        byte b = this.a;
        int i2 = 0;
        long j = this.b;
        Object obj = this.d;
        Object obj2 = this.c;
        switch (b) {
            case 2:
                e43 e43Var = (e43) obj2;
                l61 l61Var = (l61) obj;
                if (!l61Var.R) {
                    l61Var.setLoading(true);
                    TL_phone.getGroupCallStreamRtmpUrl getgroupcallstreamrtmpurl = new TL_phone.getGroupCallStreamRtmpUrl();
                    getgroupcallstreamrtmpurl.peer = li7.s1(e43Var.a).j1(j);
                    getgroupcallstreamrtmpurl.revoke = true;
                    ConnectionsManager.getInstance(e43Var.a).sendRequest(getgroupcallstreamrtmpurl, new c43(e43Var, l61Var, (byte) 0));
                    return;
                }
                return;
            case 3:
                e eVar = (e) obj2;
                TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                hp1 hp1Var = new hp1(eVar, this.b, twoStepVerificationActivity, (zt0) obj, (byte) 3);
                twoStepVerificationActivity.Z = (byte) 1;
                twoStepVerificationActivity.b0 = hp1Var;
                twoStepVerificationActivity.y0(new s65(eVar, twoStepVerificationActivity, (byte) 0));
                return;
            case 4:
                xe5 xe5Var = (xe5) obj2;
                e eVar2 = (e) xe5Var.X1.N().getFragmentStack().get(xe5Var.X1.N().getFragmentStack().size() - 1);
                li7.s1(xe5Var.j1.a).k(xe5Var.U0(), (TLRPC.User) obj, null, eVar2, false, new gu(xe5Var, j, (byte) 16), null);
                return;
            case 9:
                d3b d3bVar = (d3b) obj2;
                u11 h = ceVar.h(-1, true, true);
                h.d();
                TL_stars.deleteStarGift deletestargift = new TL_stars.deleteStarGift();
                deletestargift.stargift = (TL_stars.InputSavedStarGift) obj;
                ConnectionsManager.getInstance(d3bVar.a).sendRequest(deletestargift, new de7(d3bVar, h, this.b, (byte) 16));
                return;
            default:
                zhb zhbVar = (zhb) obj2;
                ArrayList arrayList = (ArrayList) obj;
                zhbVar.d.put(Long.valueOf(j), arrayList);
                int size = arrayList.size();
                while (i2 < size) {
                    Object obj3 = arrayList.get(i2);
                    i2++;
                    zhbVar.b.k(((Long) obj3).longValue(), Boolean.TRUE);
                }
                zhbVar.j(true);
                zhbVar.f(true);
                zhbVar.g(true);
                ceVar.dismiss();
                zhbVar.y.M = true;
                return;
        }
    }

    public yt0(Object obj, Object obj2, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
    }

    @Override
    public final void O(View view, float f, float f2) {
    }
}
