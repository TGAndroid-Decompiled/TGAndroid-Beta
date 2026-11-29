package defpackage;

import android.graphics.drawable.BitmapDrawable;
import org.telegram.tgnet.TLRPC;
public final class yc0 {
    public final ep5 a;
    public final ep5 b;
    public final ep5 c;
    public final String d;
    public final String e;
    public final String f;
    public final BitmapDrawable g;
    public final Object h;
    public final ed0[] i;
    public final ad0 j;

    public yc0(ep5 ep5Var, ep5 ep5Var2, ep5 ep5Var3, String str, String str2, String str3, BitmapDrawable bitmapDrawable, Object obj, ed0[] ed0VarArr, ad0 ad0Var) {
        this.a = ep5Var;
        this.b = ep5Var2;
        this.c = ep5Var3;
        this.d = str;
        this.e = str2;
        this.f = str3;
        this.g = bitmapDrawable;
        this.h = obj;
        this.i = ed0VarArr;
        this.j = ad0Var;
    }

    public static yc0 a(TLRPC.Chat chat, TLRPC.ChatFull chatFull, ed0... ed0VarArr) {
        String str;
        BitmapDrawable bitmapDrawable;
        ep5 ep5Var;
        String str2;
        TLRPC.ChatPhoto chatPhoto;
        ep5 m = ep5.m(aec.t0, 0, chat);
        ep5 m2 = ep5.m(aec.t0, 1, chat);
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
            TLRPC.VideoSize x = ad4.x(1000, chatFull.chat_photo.video_sizes);
            ep5Var = ep5.j(x, chatFull.chat_photo);
            str2 = ad4.r(null, x);
        } else {
            ep5Var = null;
            str2 = null;
        }
        if (ep5Var != null && ep5Var.p == 2) {
            str3 = "g";
        }
        return new yc0(m, m2, ep5Var, str, str3, str2, bitmapDrawable, chat, ed0VarArr, null);
    }

    public static yc0 b(TLRPC.User user, int i, ed0... ed0VarArr) {
        String str;
        TLRPC.UserProfilePhoto userProfilePhoto;
        ep5 m = ep5.m(aec.t0, 0, user);
        ep5 m2 = ep5.m(aec.t0, 1, user);
        BitmapDrawable bitmapDrawable = null;
        if (m2 != null && (m2.k instanceof TLRPC.TL_photoStrippedSize)) {
            str = "b";
        } else {
            str = null;
        }
        if (user != null && (userProfilePhoto = user.photo) != null) {
            bitmapDrawable = userProfilePhoto.strippedBitmap;
        }
        return new yc0(m, m2, null, str, null, null, bitmapDrawable, user, ed0VarArr, new ad0(i, op7.E0, user));
    }

    public static yc0 c(TLRPC.User user, TLRPC.UserFull userFull, ed0... ed0VarArr) {
        String str;
        BitmapDrawable bitmapDrawable;
        ep5 ep5Var;
        String str2;
        TLRPC.UserProfilePhoto userProfilePhoto;
        TLRPC.Photo photo;
        ep5 m = ep5.m(aec.t0, 0, userFull.user);
        String str3 = null;
        if (m == null && (photo = userFull.profile_photo) != null) {
            m = ep5.i(ad4.w(photo.sizes, 500, false, null, false), userFull.profile_photo);
        }
        ep5 ep5Var2 = m;
        ep5 m2 = ep5.m(aec.t0, 1, userFull.user);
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
            TLRPC.VideoSize x = ad4.x(1000, userFull.profile_photo.video_sizes);
            ep5 j = ep5.j(x, userFull.profile_photo);
            str2 = ad4.r(null, x);
            ep5Var = j;
        } else {
            ep5Var = null;
            str2 = null;
        }
        if (ep5Var != null && ep5Var.p == 2) {
            str3 = "g";
        }
        return new yc0(ep5Var2, m2, ep5Var, str, str3, str2, bitmapDrawable, userFull.user, ed0VarArr, null);
    }
}
