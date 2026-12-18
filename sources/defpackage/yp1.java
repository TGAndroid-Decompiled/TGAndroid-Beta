package defpackage;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.provider.MediaStore;
import java.util.ArrayList;
import java.util.concurrent.Callable;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.TwoStepVerificationActivity;
public final class yp1 implements ck, mj3, cqc, wd, ez5, ypb, d65, azb {
    public final byte a;
    public final long b;
    public final Object c;
    public final Object d;
    public final Object e;

    public yp1(Object obj, long j, e eVar, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
        this.d = eVar;
        this.e = obj2;
    }

    @Override
    public final boolean A() {
        return false;
    }

    @Override
    public final void B(int i, int i2, boolean z) {
        byte b = this.a;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                ((zw1) obj3).V8((ArrayList) obj2, this.b, (cba) obj, z, i);
                return;
            default:
                e08 e08Var = (e08) obj3;
                ArrayList arrayList = (ArrayList) obj2;
                cba cbaVar = (cba) obj;
                if (z) {
                    noa B = noa.B(e08Var.a.getCurrentAccount());
                    long j = this.b;
                    B.p0(arrayList, j, false, false, true, i, 0, null, -1, 0L, 0L, null);
                    cm.g3(new c08(e08Var, j, (byte) 2), 400L);
                    cbaVar.dismiss();
                    return;
                }
                return;
        }
    }

    @Override
    public final void a(TLRPC.TL_textWithEntities tL_textWithEntities, boolean z) {
        pcb pcbVar = (pcb) this.c;
        e65 e65Var = (e65) this.d;
        TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.e;
        if (e65Var.E1) {
            return;
        }
        pcbVar.Y0(tL_starGiftUnique, this.b, tL_textWithEntities, z, e65Var);
    }

    @Override
    public final ScheduledFuture b(uu6 uu6Var) {
        byte b = this.a;
        Object obj = this.e;
        long j = this.b;
        Object obj2 = this.d;
        lj3 lj3Var = (lj3) this.c;
        switch (b) {
            case 1:
                return lj3Var.b.schedule(new jj3(lj3Var, (Runnable) obj2, uu6Var, (byte) 1), j, (TimeUnit) obj);
            default:
                return lj3Var.b.schedule(new kj3(lj3Var, (Callable) obj2, uu6Var, (byte) 0), j, (TimeUnit) obj);
        }
    }

    @Override
    public final void b0(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, TLRPC.VideoSize videoSize) {
        zw1 zw1Var = (zw1) this.c;
        TLRPC.FileLocation[] fileLocationArr = (TLRPC.FileLocation[]) this.d;
        TLRPC.FileLocation[] fileLocationArr2 = (TLRPC.FileLocation[]) this.e;
        if (inputFile == null && inputFile2 == null && videoSize == null) {
            fileLocationArr[0] = photoSize2.location;
            fileLocationArr2[0] = photoSize.location;
            return;
        }
        TLRPC.TL_photos_uploadProfilePhoto tL_photos_uploadProfilePhoto = new TLRPC.TL_photos_uploadProfilePhoto();
        if (inputFile != null) {
            tL_photos_uploadProfilePhoto.file = inputFile;
            tL_photos_uploadProfilePhoto.flags |= 1;
        }
        if (inputFile2 != null) {
            tL_photos_uploadProfilePhoto.video = inputFile2;
            int i = tL_photos_uploadProfilePhoto.flags;
            tL_photos_uploadProfilePhoto.video_start_ts = d;
            tL_photos_uploadProfilePhoto.flags = i | 6;
        }
        if (videoSize != null) {
            tL_photos_uploadProfilePhoto.video_emoji_markup = videoSize;
            tL_photos_uploadProfilePhoto.flags |= 16;
        }
        zw1Var.getConnectionsManager().sendRequest(tL_photos_uploadProfilePhoto, new nv2(zw1Var, fileLocationArr, str, fileLocationArr2, this.b));
    }

    @Override
    public final boolean f() {
        return true;
    }

    @Override
    public final qs8 getCloseIntoObject() {
        return null;
    }

    @Override
    public final String getInitialSearchString() {
        return null;
    }

    @Override
    public final void h(TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP) {
        e eVar = (e) this.c;
        TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.d;
        nu0 nu0Var = (nu0) this.e;
        int currentAccount = eVar.getCurrentAccount();
        boolean[] zArr = lc5.a;
        if (zArr[currentAccount]) {
            return;
        }
        zArr[currentAccount] = true;
        lc5.b(eVar, this.b, tL_inputCheckPasswordSRP, twoStepVerificationActivity, nu0Var, null);
    }

    @Override
    public final Object i() {
        vb0 vb0Var = (vb0) this.c;
        Iterable iterable = (Iterable) this.d;
        nc0 nc0Var = (nc0) this.e;
        p8a p8aVar = (p8a) vb0Var.c;
        p8aVar.getClass();
        if (iterable.iterator().hasNext()) {
            String concat = "UPDATE events SET num_attempts = num_attempts + 1 WHERE _id in ".concat(p8a.i(iterable));
            SQLiteDatabase a = p8aVar.a();
            a.beginTransaction();
            try {
                a.compileStatement(concat).execute();
                Cursor rawQuery = a.rawQuery("SELECT COUNT(*), transport_name FROM events WHERE num_attempts >= 16 GROUP BY transport_name", null);
                while (rawQuery.moveToNext()) {
                    int i = rawQuery.getInt(0);
                    p8aVar.e(i, dq6.MAX_RETRIES_REACHED, rawQuery.getString(1));
                }
                rawQuery.close();
                a.compileStatement("DELETE FROM events WHERE num_attempts >= 16").execute();
                a.setTransactionSuccessful();
            } finally {
                a.endTransaction();
            }
        }
        p8aVar.c(new o22(((cn2) vb0Var.g).u() + this.b, nc0Var));
        return null;
    }

    @Override
    public final Bitmap j(BitmapFactory.Options options) {
        f29 f29Var = (f29) this.c;
        aqb aqbVar = (aqb) this.d;
        long j = this.b;
        String str = (String) this.e;
        if (aqbVar.K) {
            String str2 = aqbVar.N;
            if (str2 != null) {
                return BitmapFactory.decodeFile(str2, options);
            }
            try {
                return MediaStore.Video.Thumbnails.getThumbnail(f29Var.getContext().getContentResolver(), j, 1, options);
            } catch (Throwable unused) {
                f29Var.invalidate();
                return null;
            }
        }
        return BitmapFactory.decodeFile(str, options);
    }

    @Override
    public final void p(ee eeVar, int i) {
        byte b = this.a;
        boolean z = false;
        Object obj = this.e;
        Object obj2 = this.d;
        long j = this.b;
        Object obj3 = this.c;
        switch (b) {
            case 4:
                bg2 bg2Var = (bg2) obj3;
                Runnable runnable = (Runnable) obj;
                gk2 gk2Var = ((gk2[]) obj2)[0];
                if (gk2Var != null && gk2Var.b()) {
                    z = true;
                }
                rk5.l1(bg2Var, z, j, runnable);
                return;
            default:
                TLRPC.User user = (TLRPC.User) obj;
                ProfileActivity profileActivity = ((z69) obj3).b;
                profileActivity.Q1 = true;
                Bundle m = xv2.m("scrollToTopOnResume", true);
                long j2 = -j;
                m.putLong("chat_id", j2);
                if (profileActivity.getMessagesController().C(m, (bp3) obj2, null, null)) {
                    zw1 zw1Var = new zw1(m);
                    profileActivity.getNotificationCenter().n(profileActivity, 4);
                    profileActivity.getNotificationCenter().k(4, new Object[0]);
                    profileActivity.getMessagesController().k(j2, user, null, zw1Var, true, null, null);
                    profileActivity.presentFragment(zw1Var, true);
                    return;
                }
                return;
        }
    }

    public yp1(Object obj, Object obj2, long j, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
        this.e = obj3;
    }

    public yp1(Object obj, Object obj2, Object obj3, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = j;
    }

    @Override
    public final void a0() {
    }

    @Override
    public final void M(float f) {
    }

    @Override
    public final void U(boolean z, boolean z2) {
    }
}
