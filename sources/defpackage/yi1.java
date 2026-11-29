package defpackage;

import android.graphics.RectF;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class yi1 implements Runnable {
    public final byte a;
    public final TLRPC.PhotoSize b;
    public final TLRPC.InputFile c;
    public final TLRPC.InputFile d;
    public final TLRPC.VideoSize e;
    public final TLRPC.PhotoSize f;
    public final double h;
    public final String n;
    public final tp5 r;

    public yi1(e eVar, TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, TLRPC.VideoSize videoSize, String str, double d, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, byte b) {
        this.a = b;
        this.r = (tp5) eVar;
        this.c = inputFile;
        this.d = inputFile2;
        this.e = videoSize;
        this.n = str;
        this.h = d;
        this.b = photoSize;
        this.f = photoSize2;
    }

    @Override
    public final void run() {
        long j;
        byte b = this.a;
        double d = this.h;
        String str = this.n;
        TLRPC.VideoSize videoSize = this.e;
        TLRPC.InputFile inputFile = this.d;
        TLRPC.InputFile inputFile2 = this.c;
        TLRPC.PhotoSize photoSize = this.f;
        TLRPC.PhotoSize photoSize2 = this.b;
        tp5 tp5Var = this.r;
        switch (b) {
            case 0:
                gj1 gj1Var = (gj1) tp5Var;
                if (inputFile2 == null && inputFile == null) {
                    TLRPC.FileLocation fileLocation = photoSize2.location;
                    gj1Var.E = fileLocation;
                    gj1Var.F = photoSize.location;
                    gj1Var.f.n(ep5.e(fileLocation), "50_50", gj1Var.w, null);
                    gj1Var.j0(true, false);
                    return;
                }
                gj1Var.n0 = inputFile2;
                gj1Var.o0 = inputFile;
                gj1Var.p0 = videoSize;
                gj1Var.q0 = str;
                gj1Var.r0 = d;
                if (gj1Var.s0) {
                    ie ieVar = gj1Var.w0;
                    if (ieVar != null) {
                        try {
                            ieVar.dismiss();
                            gj1Var.w0 = null;
                        } catch (Exception e) {
                            fd4.g(e, true);
                        }
                    }
                    gj1Var.m0(false);
                    gj1Var.t0 = false;
                    gj1Var.a.performClick();
                }
                gj1Var.j0(false, true);
                gj1Var.n.setImageDrawable(null);
                return;
            case 1:
                ja2 ja2Var = (ja2) tp5Var;
                TLRPC.FileLocation fileLocation2 = photoSize2.location;
                ja2Var.v0 = fileLocation2;
                TLRPC.InputFile inputFile3 = this.c;
                TLRPC.InputFile inputFile4 = this.d;
                TLRPC.VideoSize videoSize2 = this.e;
                if (inputFile3 == null && inputFile4 == null && videoSize2 == null) {
                    mc0 mc0Var = ja2Var.e;
                    ep5 e2 = ep5.e(fileLocation2);
                    rc0 rc0Var = ja2Var.r;
                    Object obj = ja2Var.D0;
                    if (obj == null) {
                        obj = ja2Var.x0;
                    }
                    mc0Var.n(e2, "50_50", rc0Var, obj);
                    ja2Var.c0.o(2131232053, nd6.M0(2131752146, "ChatSetNewPhoto"), true);
                    if (ja2Var.S0 == null) {
                        ja2Var.S0 = new q49(2131623965, hm.L(50.0f), hm.L(50.0f), false, null);
                    }
                    ja2Var.c0.e.setTranslationX(-hm.L(8.0f));
                    ja2Var.c0.e.setAnimation(ja2Var.S0);
                    ja2Var.s0(true, false);
                    return;
                }
                int i = (ja2Var.C0 > 0L ? 1 : (ja2Var.C0 == 0L ? 0 : -1));
                double d2 = this.h;
                if (i != 0) {
                    TLRPC.User user = ja2Var.D0;
                    if (user != null) {
                        user.photo = new TLRPC.TL_userProfilePhoto();
                        TLRPC.UserProfilePhoto userProfilePhoto = ja2Var.D0.photo;
                        if (inputFile3 != null) {
                            j = inputFile3.id;
                        } else if (inputFile4 != null) {
                            j = inputFile4.id;
                        } else {
                            j = 0;
                        }
                        userProfilePhoto.photo_id = j;
                        userProfilePhoto.photo_big = photoSize.location;
                        userProfilePhoto.photo_small = photoSize2.location;
                        ja2Var.getMessagesController().j4(ja2Var.D0, true, false);
                    }
                    TLRPC.TL_photos_uploadProfilePhoto tL_photos_uploadProfilePhoto = new TLRPC.TL_photos_uploadProfilePhoto();
                    if (inputFile3 != null) {
                        tL_photos_uploadProfilePhoto.file = inputFile3;
                        tL_photos_uploadProfilePhoto.flags |= 1;
                    }
                    if (inputFile4 != null) {
                        tL_photos_uploadProfilePhoto.video = inputFile4;
                        int i2 = tL_photos_uploadProfilePhoto.flags;
                        tL_photos_uploadProfilePhoto.video_start_ts = d2;
                        tL_photos_uploadProfilePhoto.flags = i2 | 6;
                    }
                    if (videoSize2 != null) {
                        tL_photos_uploadProfilePhoto.video_emoji_markup = videoSize2;
                        tL_photos_uploadProfilePhoto.flags |= 16;
                    }
                    tL_photos_uploadProfilePhoto.bot = ja2Var.getMessagesController().r1(ja2Var.D0);
                    tL_photos_uploadProfilePhoto.flags |= 32;
                    ja2Var.getConnectionsManager().sendRequest(tL_photos_uploadProfilePhoto, new ca2(ja2Var, (byte) 1));
                } else {
                    ja2Var.getMessagesController().z(ja2Var.w0, null, inputFile3, inputFile4, videoSize2, d2, this.n, photoSize2.location, photoSize.location, null);
                }
                if (ja2Var.N0) {
                    try {
                        ie ieVar2 = ja2Var.b;
                        if (ieVar2 != null && ieVar2.isShowing()) {
                            ja2Var.b.dismiss();
                            ja2Var.b = null;
                        }
                    } catch (Exception e3) {
                        fd4.g(e3, true);
                    }
                    ja2Var.O0 = false;
                    ja2Var.a.performClick();
                }
                ja2Var.s0(false, true);
                return;
            case 2:
                dp2 dp2Var = (dp2) tp5Var;
                TLRPC.FileLocation fileLocation3 = photoSize2.location;
                dp2Var.H = fileLocation3;
                TLRPC.InputFile inputFile5 = this.c;
                TLRPC.InputFile inputFile6 = this.d;
                TLRPC.VideoSize videoSize3 = this.e;
                if (inputFile5 == null && inputFile6 == null && videoSize3 == null) {
                    dp2Var.x.n(ep5.e(fileLocation3), "50_50", dp2Var.F, dp2Var.J);
                    dp2Var.f0(true, false);
                } else {
                    dp2Var.getMessagesController().z(dp2Var.c, null, inputFile5, inputFile6, videoSize3, this.h, this.n, photoSize2.location, photoSize.location, null);
                    dp2Var.f0(false, true);
                }
                dp2Var.e.g3.O(true);
                return;
            case 3:
                oa5 oa5Var = (oa5) tp5Var;
                long j2 = oa5Var.e;
                db5 db5Var = oa5Var.f;
                k5 k5Var = db5Var.n1;
                TLRPC.InputFile inputFile7 = this.c;
                TLRPC.InputFile inputFile8 = this.d;
                TLRPC.VideoSize videoSize4 = this.e;
                if (inputFile7 == null && inputFile8 == null && videoSize4 == null) {
                    oa5Var.c = photoSize2.location;
                    TLRPC.FileLocation fileLocation4 = photoSize.location;
                    oa5Var.b = fileLocation4;
                    ep5 e4 = ep5.e(fileLocation4);
                    oa5Var.d = e4;
                    db5Var.l1.A(e4, ep5.e(oa5Var.c));
                    hm.V3(db5Var.J1);
                    return;
                }
                int i3 = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
                double d3 = this.h;
                String str2 = this.n;
                if (i3 > 0) {
                    TLRPC.TL_photos_uploadProfilePhoto tL_photos_uploadProfilePhoto2 = new TLRPC.TL_photos_uploadProfilePhoto();
                    if (inputFile7 != null) {
                        tL_photos_uploadProfilePhoto2.file = inputFile7;
                        tL_photos_uploadProfilePhoto2.flags |= 1;
                    }
                    if (inputFile8 != null) {
                        tL_photos_uploadProfilePhoto2.video = inputFile8;
                        int i4 = tL_photos_uploadProfilePhoto2.flags;
                        tL_photos_uploadProfilePhoto2.video_start_ts = d3;
                        tL_photos_uploadProfilePhoto2.flags = i4 | 6;
                    }
                    if (videoSize4 != null) {
                        tL_photos_uploadProfilePhoto2.video_emoji_markup = videoSize4;
                        tL_photos_uploadProfilePhoto2.flags |= 16;
                    }
                    ConnectionsManager.getInstance(k5Var.a).sendRequest(tL_photos_uploadProfilePhoto2, new sx3(oa5Var, str2, (byte) 9));
                    return;
                }
                ye7.t1(k5Var.a).z(-j2, null, inputFile7, inputFile8, videoSize4, d3, str2, photoSize2.location, photoSize.location, new na5(oa5Var, (byte) 0));
                return;
            case 4:
                re5 re5Var = (re5) tp5Var;
                if (inputFile2 == null && inputFile == null && videoSize == null) {
                    TLRPC.FileLocation fileLocation5 = photoSize2.location;
                    re5Var.E = fileLocation5;
                    re5Var.F = photoSize.location;
                    re5Var.d.n(ep5.e(fileLocation5), "50_50", re5Var.r, null);
                    re5Var.e0(true, false);
                    return;
                }
                re5Var.G = inputFile2;
                re5Var.H = inputFile;
                re5Var.I = videoSize;
                re5Var.J = str;
                re5Var.K = d;
                if (re5Var.M) {
                    re5Var.getMessagesController().S(re5Var.c.getText().toString(), re5Var.L, null, re5Var.Q, re5Var.T, re5Var.V, re5Var.U, re5Var.X, re5Var);
                }
                re5Var.e0(false, true);
                re5Var.f.setImageDrawable(null);
                return;
            case 5:
                RectF rectF = ProfileActivity.e7;
                ((ProfileActivity) tp5Var).E2(this.c, this.d, this.e, this.h, this.n, this.b, this.f);
                return;
            default:
                ((mea) tp5Var).f0(this.c, this.d, this.e, this.h, this.n, this.b, this.f);
                return;
        }
    }

    public yi1(dp2 dp2Var, TLRPC.PhotoSize photoSize, TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, TLRPC.VideoSize videoSize, double d, String str, TLRPC.PhotoSize photoSize2) {
        this.a = (byte) 2;
        this.r = dp2Var;
        this.b = photoSize;
        this.c = inputFile;
        this.d = inputFile2;
        this.e = videoSize;
        this.h = d;
        this.n = str;
        this.f = photoSize2;
    }

    public yi1(tp5 tp5Var, TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, TLRPC.VideoSize videoSize, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, byte b) {
        this.a = b;
        this.r = tp5Var;
        this.c = inputFile;
        this.d = inputFile2;
        this.e = videoSize;
        this.h = d;
        this.n = str;
        this.b = photoSize;
        this.f = photoSize2;
    }

    public yi1(ja2 ja2Var, TLRPC.PhotoSize photoSize, TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, TLRPC.VideoSize videoSize, TLRPC.PhotoSize photoSize2, double d, String str) {
        this.a = (byte) 1;
        this.r = ja2Var;
        this.b = photoSize;
        this.c = inputFile;
        this.d = inputFile2;
        this.e = videoSize;
        this.f = photoSize2;
        this.h = d;
        this.n = str;
    }
}
