package defpackage;

import android.graphics.drawable.BitmapDrawable;
import org.telegram.tgnet.TLRPC;
public final class wc0 {
    public final er5 a;
    public final er5 b;
    public final er5 c;
    public final String d;
    public final String e;
    public final String f;
    public final BitmapDrawable g;
    public final Object h;
    public final cd0[] i;
    public final yc0 j;

    public wc0(er5 er5Var, er5 er5Var2, er5 er5Var3, String str, String str2, String str3, BitmapDrawable bitmapDrawable, Object obj, cd0[] cd0VarArr, yc0 yc0Var) {
        this.a = er5Var;
        this.b = er5Var2;
        this.c = er5Var3;
        this.d = str;
        this.e = str2;
        this.f = str3;
        this.g = bitmapDrawable;
        this.h = obj;
        this.i = cd0VarArr;
        this.j = yc0Var;
    }

    public static wc0 a(TLRPC.Chat chat, TLRPC.ChatFull chatFull, cd0... cd0VarArr) {
        String str;
        BitmapDrawable bitmapDrawable;
        er5 er5Var;
        String str2;
        TLRPC.ChatPhoto chatPhoto;
        er5 m = er5.m(ygc.t0, 0, chat);
        er5 m2 = er5.m(ygc.t0, 1, chat);
        String str3 = null;
        if (m2 != null && (m2.k instanceof TLRPC.TL_photoStrippedSize)) {
            str = "b";
        } else {
            str = null;
        }
        if (chat != null && (chatPhoto = chat.photo) != null) {
            bitmapDrawable = chatPhoto.strippedBitmap;
        } else {
            bitmapDrawable = null;
        }
        TLRPC.Photo photo = chatFull.chat_photo;
        if (photo != null && !photo.video_sizes.isEmpty()) {
            TLRPC.VideoSize y = qe4.y(1000, chatFull.chat_photo.video_sizes);
            er5Var = er5.j(y, chatFull.chat_photo);
            str2 = qe4.s(null, y);
        } else {
            er5Var = null;
            str2 = null;
        }
        if (er5Var != null && er5Var.p == 2) {
            str3 = "g";
        }
        return new wc0(m, m2, er5Var, str, str3, str2, bitmapDrawable, chat, cd0VarArr, null);
    }

    public static wc0 b(TLRPC.User user, int i, cd0... cd0VarArr) {
        String str;
        TLRPC.UserProfilePhoto userProfilePhoto;
        er5 m = er5.m(ygc.t0, 0, user);
        er5 m2 = er5.m(ygc.t0, 1, user);
        BitmapDrawable bitmapDrawable = null;
        if (m2 != null && (m2.k instanceof TLRPC.TL_photoStrippedSize)) {
            str = "b";
        } else {
            str = null;
        }
        if (user != null && (userProfilePhoto = user.photo) != null) {
            bitmapDrawable = userProfilePhoto.strippedBitmap;
        }
        return new wc0(m, m2, null, str, null, null, bitmapDrawable, user, cd0VarArr, new yc0(i, es7.E0, user));
    }

    public static wc0 c(TLRPC.User user, TLRPC.UserFull userFull, cd0... cd0VarArr) {
        String str;
        BitmapDrawable bitmapDrawable;
        er5 er5Var;
        String str2;
        TLRPC.UserProfilePhoto userProfilePhoto;
        TLRPC.Photo photo;
        er5 m = er5.m(ygc.t0, 0, userFull.user);
        String str3 = null;
        if (m == null && (photo = userFull.profile_photo) != null) {
            m = er5.i(qe4.x(photo.sizes, 500, false, null, false), userFull.profile_photo);
        }
        er5 er5Var2 = m;
        er5 m2 = er5.m(ygc.t0, 1, userFull.user);
        if (m2 != null && (m2.k instanceof TLRPC.TL_photoStrippedSize)) {
            str = "b";
        } else {
            str = null;
        }
        if (user != null && (userProfilePhoto = user.photo) != null) {
            bitmapDrawable = userProfilePhoto.strippedBitmap;
        } else {
            bitmapDrawable = null;
        }
        TLRPC.Photo photo2 = userFull.profile_photo;
        if (photo2 != null && !photo2.video_sizes.isEmpty()) {
            TLRPC.VideoSize y = qe4.y(1000, userFull.profile_photo.video_sizes);
            er5 j = er5.j(y, userFull.profile_photo);
            str2 = qe4.s(null, y);
            er5Var = j;
        } else {
            er5Var = null;
            str2 = null;
        }
        if (er5Var != null && er5Var.p == 2) {
            str3 = "g";
        }
        return new wc0(er5Var2, m2, er5Var, str, str3, str2, bitmapDrawable, userFull.user, cd0VarArr, null);
    }
}
