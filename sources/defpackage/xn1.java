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
public final class xn1 implements gj, if3, ecc, ed, yq5, adb, vy4, ulb {
    public final byte a;
    public final long b;
    public final Object c;
    public final Object d;
    public final Object e;

    public xn1(Object obj, long j, e eVar, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
        this.d = eVar;
        this.e = obj2;
    }

    @Override
    public final void U(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, TLRPC.VideoSize videoSize) {
        ov1 ov1Var = (ov1) this.c;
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
        ov1Var.getConnectionsManager().sendRequest(tL_photos_uploadProfilePhoto, new us2(ov1Var, fileLocationArr, str, fileLocationArr2, this.b));
    }

    @Override
    public final ScheduledFuture a(final m25 m25Var) {
        byte b = this.a;
        Object obj = this.e;
        long j = this.b;
        Object obj2 = this.d;
        final hf3 hf3Var = (hf3) this.c;
        switch (b) {
            case 1:
                return hf3Var.b.schedule(new ff3(hf3Var, (Runnable) obj2, m25Var, (byte) 1), j, (TimeUnit) obj);
            default:
                final Callable callable = (Callable) obj2;
                return hf3Var.b.schedule(new Callable() {
                    @Override
                    public final Object call() {
                        return hf3.this.a.submit(new fw2(callable, m25Var, (byte) 29));
                    }
                }, j, (TimeUnit) obj);
        }
    }

    @Override
    public final void b(TLRPC.TL_textWithEntities tL_textWithEntities, boolean z) {
        wza wzaVar = (wza) this.c;
        wy4 wy4Var = (wy4) this.d;
        TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.e;
        wzaVar.getClass();
        if (wy4Var.B1) {
            return;
        }
        wzaVar.Y0(tL_starGiftUnique, this.b, tL_textWithEntities, z, wy4Var);
    }

    @Override
    public final boolean d() {
        return true;
    }

    @Override
    public final void g(TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP) {
        e eVar = (e) this.c;
        TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.d;
        ct0 ct0Var = (ct0) this.e;
        int currentAccount = eVar.getCurrentAccount();
        boolean[] zArr = p45.a;
        if (zArr[currentAccount]) {
            return;
        }
        zArr[currentAccount] = true;
        p45.b(eVar, this.b, tL_inputCheckPasswordSRP, twoStepVerificationActivity, ct0Var, null);
    }

    @Override
    public final rh8 getCloseIntoObject() {
        return null;
    }

    @Override
    public final String getInitialSearchString() {
        return null;
    }

    @Override
    public final Bitmap h(BitmapFactory.Options options) {
        dr8 dr8Var = (dr8) this.c;
        cdb cdbVar = (cdb) this.d;
        long j = this.b;
        String str = (String) this.e;
        if (cdbVar.K) {
            String str2 = cdbVar.N;
            if (str2 != null) {
                return BitmapFactory.decodeFile(str2, options);
            }
            try {
                return MediaStore.Video.Thumbnails.getThumbnail(dr8Var.getContext().getContentResolver(), j, 1, options);
            } catch (Throwable unused) {
                dr8Var.invalidate();
                return null;
            }
        }
        return BitmapFactory.decodeFile(str, options);
    }

    @Override
    public final Object n() {
        la0 la0Var = (la0) this.c;
        Iterable iterable = (Iterable) this.d;
        db0 db0Var = (db0) this.e;
        ww9 ww9Var = (ww9) la0Var.c;
        ww9Var.getClass();
        if (iterable.iterator().hasNext()) {
            String concat = "UPDATE events SET num_attempts = num_attempts + 1 WHERE _id in ".concat(ww9.g(iterable));
            SQLiteDatabase a = ww9Var.a();
            a.beginTransaction();
            try {
                a.compileStatement(concat).execute();
                Cursor rawQuery = a.rawQuery("SELECT COUNT(*), transport_name FROM events WHERE num_attempts >= 16 GROUP BY transport_name", null);
                while (rawQuery.moveToNext()) {
                    int i = rawQuery.getInt(0);
                    ww9Var.e(i, jh6.MAX_RETRIES_REACHED, rawQuery.getString(1));
                }
                rawQuery.close();
                a.compileStatement("DELETE FROM events WHERE num_attempts >= 16").execute();
                a.setTransactionSuccessful();
            } finally {
                a.endTransaction();
            }
        }
        ww9Var.c(new u02(((rk2) la0Var.g).e() + this.b, db0Var));
        return null;
    }

    @Override
    public final void r(hd hdVar, int i) {
        byte b = this.a;
        boolean z = false;
        Object obj = this.e;
        Object obj2 = this.d;
        long j = this.b;
        Object obj3 = this.c;
        switch (b) {
            case 4:
                yd2 yd2Var = (yd2) obj3;
                Runnable runnable = (Runnable) obj;
                vh2 vh2Var = ((vh2[]) obj2)[0];
                if (vh2Var != null && vh2Var.b()) {
                    z = true;
                }
                jc5.l1(yd2Var, z, j, runnable);
                return;
            default:
                TLRPC.User user = (TLRPC.User) obj;
                ProfileActivity profileActivity = ((uv8) obj3).b;
                profileActivity.N1 = true;
                Bundle l = et2.l("scrollToTopOnResume", true);
                long j2 = -j;
                l.putLong("chat_id", j2);
                if (profileActivity.getMessagesController().C(l, (yk3) obj2, null, null)) {
                    ov1 ov1Var = new ov1(l);
                    profileActivity.getNotificationCenter().n(profileActivity, 4);
                    profileActivity.getNotificationCenter().k(4, new Object[0]);
                    profileActivity.getMessagesController().k(j2, user, null, ov1Var, true, null, null);
                    profileActivity.presentFragment(ov1Var, true);
                    return;
                }
                return;
        }
    }

    @Override
    public final boolean x() {
        return false;
    }

    @Override
    public final void y(int i, int i2, boolean z) {
        byte b = this.a;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                ((ov1) obj3).Q8((ArrayList) obj2, this.b, (fz9) obj, z, i);
                return;
            default:
                pq7 pq7Var = (pq7) obj3;
                ArrayList arrayList = (ArrayList) obj2;
                fz9 fz9Var = (fz9) obj;
                if (z) {
                    nca B = nca.B(pq7Var.a.getCurrentAccount());
                    long j = this.b;
                    B.p0(arrayList, j, false, false, true, i, 0, null, -1, 0L, 0L, null);
                    gl.e3(new nq7(pq7Var, j, (byte) 2), 400L);
                    fz9Var.dismiss();
                    return;
                }
                return;
        }
    }

    public xn1(Object obj, Object obj2, long j, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
        this.e = obj3;
    }

    public xn1(Object obj, Object obj2, Object obj3, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = j;
    }

    @Override
    public final void H(float f) {
    }

    @Override
    public final void T() {
    }

    @Override
    public final void O(boolean z, boolean z2) {
    }
}
