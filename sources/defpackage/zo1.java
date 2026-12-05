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
public final class zo1 implements pj, bg3, qec, nd, as5, jfb, yz4, bob {
    public final byte a;
    public final long b;
    public final Object c;
    public final Object d;
    public final Object e;

    public zo1(Object obj, long j, e eVar, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
        this.d = eVar;
        this.e = obj2;
    }

    @Override
    public final void V(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, TLRPC.VideoSize videoSize) {
        bw1 bw1Var = (bw1) this.c;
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
        bw1Var.getConnectionsManager().sendRequest(tL_photos_uploadProfilePhoto, new nt2(bw1Var, fileLocationArr, str, fileLocationArr2, this.b));
    }

    @Override
    public final ScheduledFuture a(final p35 p35Var) {
        byte b = this.a;
        Object obj = this.e;
        long j = this.b;
        Object obj2 = this.d;
        final ag3 ag3Var = (ag3) this.c;
        switch (b) {
            case 1:
                return ag3Var.b.schedule(new yf3(ag3Var, (Runnable) obj2, p35Var, (byte) 1), j, (TimeUnit) obj);
            default:
                final Callable callable = (Callable) obj2;
                return ag3Var.b.schedule(new Callable() {
                    @Override
                    public final Object call() {
                        return ag3.this.a.submit(new yw2(callable, p35Var, (byte) 29));
                    }
                }, j, (TimeUnit) obj);
        }
    }

    @Override
    public final void b(TLRPC.TL_textWithEntities tL_textWithEntities, boolean z) {
        d2b d2bVar = (d2b) this.c;
        zz4 zz4Var = (zz4) this.d;
        TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.e;
        d2bVar.getClass();
        if (zz4Var.B1) {
            return;
        }
        d2bVar.Y0(tL_starGiftUnique, this.b, tL_textWithEntities, z, zz4Var);
    }

    @Override
    public final boolean d() {
        return true;
    }

    @Override
    public final Bitmap f(BitmapFactory.Options options) {
        dt8 dt8Var = (dt8) this.c;
        lfb lfbVar = (lfb) this.d;
        long j = this.b;
        String str = (String) this.e;
        if (lfbVar.K) {
            String str2 = lfbVar.N;
            if (str2 != null) {
                return BitmapFactory.decodeFile(str2, options);
            }
            try {
                return MediaStore.Video.Thumbnails.getThumbnail(dt8Var.getContext().getContentResolver(), j, 1, options);
            } catch (Throwable unused) {
                dt8Var.invalidate();
                return null;
            }
        }
        return BitmapFactory.decodeFile(str, options);
    }

    @Override
    public final pj8 getCloseIntoObject() {
        return null;
    }

    @Override
    public final String getInitialSearchString() {
        return null;
    }

    @Override
    public final Object i() {
        za0 za0Var = (za0) this.c;
        Iterable iterable = (Iterable) this.d;
        rb0 rb0Var = (rb0) this.e;
        uy9 uy9Var = (uy9) za0Var.c;
        uy9Var.getClass();
        if (iterable.iterator().hasNext()) {
            String concat = "UPDATE events SET num_attempts = num_attempts + 1 WHERE _id in ".concat(uy9.g(iterable));
            SQLiteDatabase a = uy9Var.a();
            a.beginTransaction();
            try {
                a.compileStatement(concat).execute();
                Cursor rawQuery = a.rawQuery("SELECT COUNT(*), transport_name FROM events WHERE num_attempts >= 16 GROUP BY transport_name", null);
                while (rawQuery.moveToNext()) {
                    int i = rawQuery.getInt(0);
                    uy9Var.e(i, oi6.MAX_RETRIES_REACHED, rawQuery.getString(1));
                }
                rawQuery.close();
                a.compileStatement("DELETE FROM events WHERE num_attempts >= 16").execute();
                a.setTransactionSuccessful();
            } finally {
                a.endTransaction();
            }
        }
        uy9Var.c(new h12(((el2) za0Var.g).e() + this.b, rb0Var));
        return null;
    }

    @Override
    public final void j(TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP) {
        e eVar = (e) this.c;
        TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.d;
        pt0 pt0Var = (pt0) this.e;
        int currentAccount = eVar.getCurrentAccount();
        boolean[] zArr = s55.a;
        if (zArr[currentAccount]) {
            return;
        }
        zArr[currentAccount] = true;
        s55.b(eVar, this.b, tL_inputCheckPasswordSRP, twoStepVerificationActivity, pt0Var, null);
    }

    @Override
    public final void n(qd qdVar, int i) {
        byte b = this.a;
        boolean z = false;
        Object obj = this.e;
        Object obj2 = this.d;
        long j = this.b;
        Object obj3 = this.c;
        switch (b) {
            case 4:
                le2 le2Var = (le2) obj3;
                Runnable runnable = (Runnable) obj;
                ii2 ii2Var = ((ii2[]) obj2)[0];
                if (ii2Var != null && ii2Var.b()) {
                    z = true;
                }
                nd5.l1(le2Var, z, j, runnable);
                return;
            default:
                TLRPC.User user = (TLRPC.User) obj;
                ProfileActivity profileActivity = ((sx8) obj3).b;
                profileActivity.N1 = true;
                Bundle l = zt2.l("scrollToTopOnResume", true);
                long j2 = -j;
                l.putLong("chat_id", j2);
                if (profileActivity.getMessagesController().C(l, (rl3) obj2, null, null)) {
                    bw1 bw1Var = new bw1(l);
                    profileActivity.getNotificationCenter().n(profileActivity, 4);
                    profileActivity.getNotificationCenter().k(4, new Object[0]);
                    profileActivity.getMessagesController().k(j2, user, null, bw1Var, true, null, null);
                    profileActivity.presentFragment(bw1Var, true);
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
                ((bw1) obj3).R8((ArrayList) obj2, this.b, (d1a) obj, z, i);
                return;
            default:
                bs7 bs7Var = (bs7) obj3;
                ArrayList arrayList = (ArrayList) obj2;
                d1a d1aVar = (d1a) obj;
                if (z) {
                    kea B = kea.B(bs7Var.a.getCurrentAccount());
                    long j = this.b;
                    B.p0(arrayList, j, false, false, true, i, 0, null, -1, 0L, 0L, null);
                    pl.f3(new zr7(bs7Var, j, (byte) 2), 400L);
                    d1aVar.dismiss();
                    return;
                }
                return;
        }
    }

    public zo1(Object obj, Object obj2, long j, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
        this.e = obj3;
    }

    public zo1(Object obj, Object obj2, Object obj3, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = j;
    }

    @Override
    public final void I(float f) {
    }

    @Override
    public final void U() {
    }

    @Override
    public final void P(boolean z, boolean z2) {
    }
}
