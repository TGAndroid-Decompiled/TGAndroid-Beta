package defpackage;

import android.graphics.drawable.BitmapDrawable;
import org.telegram.tgnet.TLRPC;
public final class wc0 {
    public final lr5 a;
    public final lr5 b;
    public final lr5 c;
    public final String d;
    public final String e;
    public final String f;
    public final BitmapDrawable g;
    public final Object h;
    public final cd0[] i;
    public final yc0 j;

    public wc0(lr5 lr5Var, lr5 lr5Var2, lr5 lr5Var3, String str, String str2, String str3, BitmapDrawable bitmapDrawable, Object obj, cd0[] cd0VarArr, yc0 yc0Var) {
        this.a = lr5Var;
        this.b = lr5Var2;
        this.c = lr5Var3;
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
        lr5 lr5Var;
        String str2;
        TLRPC.ChatPhoto chatPhoto;
        lr5 m = lr5.m(nic.t0, 0, chat);
        lr5 m2 = lr5.m(nic.t0, 1, chat);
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
            TLRPC.VideoSize y = ze4.y(1000, chatFull.chat_photo.video_sizes);
            lr5Var = lr5.j(y, chatFull.chat_photo);
            str2 = ze4.s(null, y);
        } else {
            lr5Var = null;
            str2 = null;
        }
        if (lr5Var != null && lr5Var.p == 2) {
            str3 = "g";
        }
        return new wc0(m, m2, lr5Var, str, str3, str2, bitmapDrawable, chat, cd0VarArr, null);
    }

    public static wc0 b(TLRPC.User user, int i, cd0... cd0VarArr) {
        String str;
        TLRPC.UserProfilePhoto userProfilePhoto;
        lr5 m = lr5.m(nic.t0, 0, user);
        lr5 m2 = lr5.m(nic.t0, 1, user);
        BitmapDrawable bitmapDrawable = null;
        if (m2 != null && (m2.k instanceof TLRPC.TL_photoStrippedSize)) {
            str = "b";
        } else {
            str = null;
        }
        if (user != null && (userProfilePhoto = user.photo) != null) {
            bitmapDrawable = userProfilePhoto.strippedBitmap;
        }
        return new wc0(m, m2, null, str, null, null, bitmapDrawable, user, cd0VarArr, new yc0(i, rt7.G0, user));
    }

    public static wc0 c(TLRPC.User user, TLRPC.UserFull userFull, cd0... cd0VarArr) {
        String str;
        BitmapDrawable bitmapDrawable;
        lr5 lr5Var;
        String str2;
        TLRPC.UserProfilePhoto userProfilePhoto;
        TLRPC.Photo photo;
        lr5 m = lr5.m(nic.t0, 0, userFull.user);
        String str3 = null;
        if (m == null && (photo = userFull.profile_photo) != null) {
            m = lr5.i(ze4.x(photo.sizes, 500, false, null, false), userFull.profile_photo);
        }
        lr5 lr5Var2 = m;
        lr5 m2 = lr5.m(nic.t0, 1, userFull.user);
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
            TLRPC.VideoSize y = ze4.y(1000, userFull.profile_photo.video_sizes);
            lr5 j = lr5.j(y, userFull.profile_photo);
            str2 = ze4.s(null, y);
            lr5Var = j;
        } else {
            lr5Var = null;
            str2 = null;
        }
        if (lr5Var != null && lr5Var.p == 2) {
            str3 = "g";
        }
        return new wc0(lr5Var2, m2, lr5Var, str, str3, str2, bitmapDrawable, userFull.user, cd0VarArr, null);
    }
}
