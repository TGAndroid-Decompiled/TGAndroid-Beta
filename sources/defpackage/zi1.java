package defpackage;

import android.graphics.RectF;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class zi1 implements Runnable {
    public final byte a;
    public final TLRPC.PhotoSize b;
    public final TLRPC.InputFile c;
    public final TLRPC.InputFile d;
    public final TLRPC.VideoSize e;
    public final TLRPC.PhotoSize f;
    public final double h;
    public final String n;
    public final as5 r;

    public zi1(e eVar, TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, TLRPC.VideoSize videoSize, String str, double d, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, byte b) {
        this.a = b;
        this.r = (as5) eVar;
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
        as5 as5Var = this.r;
        switch (b) {
            case 0:
                hj1 hj1Var = (hj1) as5Var;
                if (inputFile2 == null && inputFile == null) {
                    TLRPC.FileLocation fileLocation = photoSize2.location;
                    hj1Var.E = fileLocation;
                    hj1Var.F = photoSize.location;
                    hj1Var.f.n(lr5.e(fileLocation), "50_50", hj1Var.w, null);
                    hj1Var.j0(true, false);
                    return;
                }
                hj1Var.n0 = inputFile2;
                hj1Var.o0 = inputFile;
                hj1Var.p0 = videoSize;
                hj1Var.q0 = str;
                hj1Var.r0 = d;
                if (hj1Var.s0) {
                    qd qdVar = hj1Var.w0;
                    if (qdVar != null) {
                        try {
                            qdVar.dismiss();
                            hj1Var.w0 = null;
                        } catch (Exception e) {
                            ef4.g(e, true);
                        }
                    }
                    hj1Var.m0(false);
                    hj1Var.t0 = false;
                    hj1Var.a.performClick();
                }
                hj1Var.j0(false, true);
                hj1Var.n.setImageDrawable(null);
                return;
            case 1:
                ua2 ua2Var = (ua2) as5Var;
                TLRPC.FileLocation fileLocation2 = photoSize2.location;
                ua2Var.v0 = fileLocation2;
                TLRPC.InputFile inputFile3 = this.c;
                TLRPC.InputFile inputFile4 = this.d;
                TLRPC.VideoSize videoSize2 = this.e;
                if (inputFile3 == null && inputFile4 == null && videoSize2 == null) {
                    kc0 kc0Var = ua2Var.e;
                    lr5 e2 = lr5.e(fileLocation2);
                    pc0 pc0Var = ua2Var.r;
                    Object obj = ua2Var.D0;
                    if (obj == null) {
                        obj = ua2Var.x0;
                    }
                    kc0Var.n(e2, "50_50", pc0Var, obj);
                    ua2Var.c0.o(2131232055, ag6.M0(2131752170, "ChatSetNewPhoto"), true);
                    if (ua2Var.S0 == null) {
                        ua2Var.S0 = new u89(2131623965, pl.M(50.0f), pl.M(50.0f), false, null);
                    }
                    ua2Var.c0.e.setTranslationX(-pl.M(8.0f));
                    ua2Var.c0.e.setAnimation(ua2Var.S0);
                    ua2Var.s0(true, false);
                    return;
                }
                int i = (ua2Var.C0 > 0L ? 1 : (ua2Var.C0 == 0L ? 0 : -1));
                double d2 = this.h;
                if (i != 0) {
                    TLRPC.User user = ua2Var.D0;
                    if (user != null) {
                        user.photo = new TLRPC.TL_userProfilePhoto();
                        TLRPC.UserProfilePhoto userProfilePhoto = ua2Var.D0.photo;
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
                        ua2Var.getMessagesController().j4(ua2Var.D0, true, false);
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
                    tL_photos_uploadProfilePhoto.bot = ua2Var.getMessagesController().q1(ua2Var.D0);
                    tL_photos_uploadProfilePhoto.flags |= 32;
                    ua2Var.getConnectionsManager().sendRequest(tL_photos_uploadProfilePhoto, new na2(ua2Var, (byte) 1));
                } else {
                    ua2Var.getMessagesController().z(ua2Var.w0, null, inputFile3, inputFile4, videoSize2, d2, this.n, photoSize2.location, photoSize.location, null);
                }
                if (ua2Var.N0) {
                    try {
                        qd qdVar2 = ua2Var.b;
                        if (qdVar2 != null && qdVar2.isShowing()) {
                            ua2Var.b.dismiss();
                            ua2Var.b = null;
                        }
                    } catch (Exception e3) {
                        ef4.g(e3, true);
                    }
                    ua2Var.O0 = false;
                    ua2Var.a.performClick();
                }
                ua2Var.s0(false, true);
                return;
            case 2:
                op2 op2Var = (op2) as5Var;
                TLRPC.FileLocation fileLocation3 = photoSize2.location;
                op2Var.H = fileLocation3;
                TLRPC.InputFile inputFile5 = this.c;
                TLRPC.InputFile inputFile6 = this.d;
                TLRPC.VideoSize videoSize3 = this.e;
                if (inputFile5 == null && inputFile6 == null && videoSize3 == null) {
                    op2Var.x.n(lr5.e(fileLocation3), "50_50", op2Var.F, op2Var.J);
                    op2Var.f0(true, false);
                } else {
                    op2Var.getMessagesController().z(op2Var.c, null, inputFile5, inputFile6, videoSize3, this.h, this.n, photoSize2.location, photoSize.location, null);
                    op2Var.f0(false, true);
                }
                op2Var.e.g3.O(true);
                return;
            case 3:
                yc5 yc5Var = (yc5) as5Var;
                long j2 = yc5Var.e;
                nd5 nd5Var = yc5Var.f;
                k5 k5Var = nd5Var.j1;
                TLRPC.InputFile inputFile7 = this.c;
                TLRPC.InputFile inputFile8 = this.d;
                TLRPC.VideoSize videoSize4 = this.e;
                if (inputFile7 == null && inputFile8 == null && videoSize4 == null) {
                    yc5Var.c = photoSize2.location;
                    TLRPC.FileLocation fileLocation4 = photoSize.location;
                    yc5Var.b = fileLocation4;
                    lr5 e4 = lr5.e(fileLocation4);
                    yc5Var.d = e4;
                    nd5Var.h1.A(e4, lr5.e(yc5Var.c));
                    pl.X3(nd5Var.F1);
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
                    ConnectionsManager.getInstance(k5Var.a).sendRequest(tL_photos_uploadProfilePhoto2, new ry3(yc5Var, str2, (byte) 9));
                    return;
                }
                kh7.s1(k5Var.a).z(-j2, null, inputFile7, inputFile8, videoSize4, d3, str2, photoSize2.location, photoSize.location, new xc5(yc5Var, (byte) 0));
                return;
            case 4:
                ah5 ah5Var = (ah5) as5Var;
                if (inputFile2 == null && inputFile == null && videoSize == null) {
                    TLRPC.FileLocation fileLocation5 = photoSize2.location;
                    ah5Var.E = fileLocation5;
                    ah5Var.F = photoSize.location;
                    ah5Var.d.n(lr5.e(fileLocation5), "50_50", ah5Var.r, null);
                    ah5Var.e0(true, false);
                    return;
                }
                ah5Var.G = inputFile2;
                ah5Var.H = inputFile;
                ah5Var.I = videoSize;
                ah5Var.J = str;
                ah5Var.K = d;
                if (ah5Var.M) {
                    ah5Var.getMessagesController().S(ah5Var.c.getText().toString(), ah5Var.L, null, ah5Var.Q, ah5Var.T, ah5Var.V, ah5Var.U, ah5Var.X, ah5Var);
                }
                ah5Var.e0(false, true);
                ah5Var.f.setImageDrawable(null);
                return;
            case 5:
                RectF rectF = ProfileActivity.a7;
                ((ProfileActivity) as5Var).C2(this.c, this.d, this.e, this.h, this.n, this.b, this.f);
                return;
            default:
                ((nia) as5Var).f0(this.c, this.d, this.e, this.h, this.n, this.b, this.f);
                return;
        }
    }

    public zi1(op2 op2Var, TLRPC.PhotoSize photoSize, TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, TLRPC.VideoSize videoSize, double d, String str, TLRPC.PhotoSize photoSize2) {
        this.a = (byte) 2;
        this.r = op2Var;
        this.b = photoSize;
        this.c = inputFile;
        this.d = inputFile2;
        this.e = videoSize;
        this.h = d;
        this.n = str;
        this.f = photoSize2;
    }

    public zi1(as5 as5Var, TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, TLRPC.VideoSize videoSize, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, byte b) {
        this.a = b;
        this.r = as5Var;
        this.c = inputFile;
        this.d = inputFile2;
        this.e = videoSize;
        this.h = d;
        this.n = str;
        this.b = photoSize;
        this.f = photoSize2;
    }

    public zi1(ua2 ua2Var, TLRPC.PhotoSize photoSize, TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, TLRPC.VideoSize videoSize, TLRPC.PhotoSize photoSize2, double d, String str) {
        this.a = (byte) 1;
        this.r = ua2Var;
        this.b = photoSize;
        this.c = inputFile;
        this.d = inputFile2;
        this.e = videoSize;
        this.f = photoSize2;
        this.h = d;
        this.n = str;
    }
}
