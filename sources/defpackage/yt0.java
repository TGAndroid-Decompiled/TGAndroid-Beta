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
public final class yt0 implements rfc, ag3, vd, NativeLifecycleLock.NativePointerCallable, we9, li7, yz9, fpb {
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
        bm.f3(new du0((iz8) this.c, this.b, tL_chatAdminRights, str, z, (bm3) this.d));
    }

    @Override
    public final Object apply(Object obj) {
        boolean z;
        String str = (String) this.c;
        SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
        byte b = ((yj6) this.d).a;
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
            sQLiteDatabase.execSQL(js8.n(j, "UPDATE log_event_dropped SET events_dropped_count = events_dropped_count + ", " WHERE log_source = ? AND reason = ?"), new String[]{str, Integer.toString(b)});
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
        profileActivity.I2(context, this.b, view, i, f, f2);
    }

    @Override
    public final Object call(long j) {
        Boolean lambda$addTrack$0;
        lambda$addTrack$0 = ((MediaStream) this.c).lambda$addTrack$0(this.b, (AudioTrack) this.d, j);
        return lambda$addTrack$0;
    }

    @Override
    public final void e(g59 g59Var) {
        ((g13) g59Var.get()).d((String) this.c, this.b, (wb0) this.d);
    }

    @Override
    public final void h(TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP) {
        ((ju0) this.c).p0(true, this.b, tL_inputCheckPasswordSRP, (TwoStepVerificationActivity) this.d);
    }

    @Override
    public final Object l() {
        jb0 jb0Var = (jb0) this.c;
        a0a a0aVar = (a0a) jb0Var.c;
        long d = ((nl2) jb0Var.g).d() + this.b;
        a0aVar.getClass();
        a0aVar.c(new q12(d, (bc0) this.d));
        return null;
    }

    @Override
    public final void m(de deVar, int i) {
        byte b = this.a;
        int i2 = 0;
        long j = this.b;
        Object obj = this.d;
        Object obj2 = this.c;
        switch (b) {
            case 2:
                g43 g43Var = (g43) obj2;
                l61 l61Var = (l61) obj;
                if (!l61Var.R) {
                    l61Var.setLoading(true);
                    TL_phone.getGroupCallStreamRtmpUrl getgroupcallstreamrtmpurl = new TL_phone.getGroupCallStreamRtmpUrl();
                    getgroupcallstreamrtmpurl.peer = xi7.s1(g43Var.a).j1(j);
                    getgroupcallstreamrtmpurl.revoke = true;
                    ConnectionsManager.getInstance(g43Var.a).sendRequest(getgroupcallstreamrtmpurl, new e43(g43Var, l61Var, (byte) 0));
                    return;
                }
                return;
            case 3:
                e eVar = (e) obj2;
                TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                kp1 kp1Var = new kp1(eVar, this.b, twoStepVerificationActivity, (zt0) obj, (byte) 3);
                twoStepVerificationActivity.a0 = (byte) 1;
                twoStepVerificationActivity.c0 = kp1Var;
                twoStepVerificationActivity.x0(new s65(eVar, twoStepVerificationActivity, (byte) 0));
                return;
            case 4:
                xe5 xe5Var = (xe5) obj2;
                e eVar2 = (e) xe5Var.X1.N().getFragmentStack().get(xe5Var.X1.N().getFragmentStack().size() - 1);
                xi7.s1(xe5Var.j1.a).k(xe5Var.U0(), (TLRPC.User) obj, null, eVar2, false, new gu(xe5Var, j, (byte) 16), null);
                return;
            case 9:
                h3b h3bVar = (h3b) obj2;
                u11 h = deVar.h(-1, true, true);
                h.d();
                TL_stars.deleteStarGift deletestargift = new TL_stars.deleteStarGift();
                deletestargift.stargift = (TL_stars.InputSavedStarGift) obj;
                ConnectionsManager.getInstance(h3bVar.a).sendRequest(deletestargift, new pe7(h3bVar, h, this.b, (byte) 16));
                return;
            default:
                fib fibVar = (fib) obj2;
                ArrayList arrayList = (ArrayList) obj;
                fibVar.d.put(Long.valueOf(j), arrayList);
                int size = arrayList.size();
                while (i2 < size) {
                    Object obj3 = arrayList.get(i2);
                    i2++;
                    fibVar.b.k(((Long) obj3).longValue(), Boolean.TRUE);
                }
                fibVar.j(true);
                fibVar.f(true);
                fibVar.g(true);
                deVar.dismiss();
                fibVar.y.M = true;
                return;
        }
    }

    @Override
    public final boolean p0(View view) {
        return false;
    }

    public yt0(Object obj, Object obj2, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
    }

    @Override
    public final void Q(View view, float f, float f2) {
    }
}
