package defpackage;

import java.io.File;
import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.ui.ActionBar.e;
public final class xf7 implements RequestDelegate {
    public final byte a = 2;
    public final Object b;
    public final String c;
    public final long d;
    public final Object e;
    public final Object f;
    public final Object g;
    public final Object h;

    public xf7(xi7 xi7Var, long j, String str, Runnable runnable, e eVar, TLRPC.TL_channels_updateUsername tL_channels_updateUsername, Runnable runnable2) {
        this.b = xi7Var;
        this.d = j;
        this.c = str;
        this.e = runnable;
        this.g = eVar;
        this.h = tL_channels_updateUsername;
        this.f = runnable2;
    }

    @Override
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        TLRPC.Photo photo;
        TLRPC.VideoSize videoSize;
        TLRPC.Photo photo2;
        String str;
        byte b = this.a;
        Object obj = this.h;
        Object obj2 = this.g;
        Object obj3 = this.f;
        Object obj4 = this.e;
        Object obj5 = this.b;
        switch (b) {
            case 0:
                xi7 xi7Var = (xi7) obj5;
                Runnable runnable = (Runnable) obj4;
                e eVar = (e) obj2;
                TLRPC.TL_channels_updateUsername tL_channels_updateUsername = (TLRPC.TL_channels_updateUsername) obj;
                Runnable runnable2 = (Runnable) obj3;
                if (!(tLObject instanceof TLRPC.TL_boolTrue) && (tL_error == null || !"USERNAME_NOT_MODIFIED".equals(tL_error.text))) {
                    bm.f3(new ig7(xi7Var, tL_error, eVar, tL_channels_updateUsername, runnable2, (byte) 0));
                    return;
                } else {
                    bm.f3(new eg7(xi7Var, this.d, this.c, runnable, (byte) 17));
                    return;
                }
            case 1:
                xi7 xi7Var2 = (xi7) obj5;
                TLRPC.TL_inputChatPhoto tL_inputChatPhoto = (TLRPC.TL_inputChatPhoto) obj4;
                TLRPC.FileLocation fileLocation = (TLRPC.FileLocation) obj3;
                TLRPC.FileLocation fileLocation2 = (TLRPC.FileLocation) obj2;
                k75 k75Var = (k75) obj;
                if (tL_error == null) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    if (tL_inputChatPhoto == null) {
                        int size = updates.updates.size();
                        int i = 0;
                        while (true) {
                            if (i < size) {
                                TLRPC.Update update = updates.updates.get(i);
                                if (update instanceof TL_update.TL_updateNewChannelMessage) {
                                    TLRPC.MessageAction messageAction = ((TL_update.TL_updateNewChannelMessage) update).message.action;
                                    if (messageAction instanceof TLRPC.TL_messageActionChatEditPhoto) {
                                        photo = messageAction.photo;
                                        if (photo instanceof TLRPC.TL_photo) {
                                        }
                                    } else {
                                        continue;
                                    }
                                    i++;
                                } else {
                                    if (update instanceof TL_update.TL_updateNewMessage) {
                                        TLRPC.MessageAction messageAction2 = ((TL_update.TL_updateNewMessage) update).message.action;
                                        if (messageAction2 instanceof TLRPC.TL_messageActionChatEditPhoto) {
                                            photo = messageAction2.photo;
                                            if (!(photo instanceof TLRPC.TL_photo)) {
                                            }
                                        } else {
                                            continue;
                                        }
                                    } else {
                                        continue;
                                    }
                                    i++;
                                }
                            } else {
                                photo = null;
                            }
                        }
                        if (photo != null) {
                            TLRPC.PhotoSize x = hf4.x(photo.sizes, 150, false, null, false);
                            if (photo.video_sizes.isEmpty()) {
                                videoSize = null;
                            } else {
                                videoSize = photo.video_sizes.get(0);
                            }
                            if (x != null && fileLocation != null) {
                                xi7Var2.getFileLoader().getClass();
                                File L = hf4.L(x, null, true, true);
                                xi7Var2.getFileLoader().getClass();
                                hf4.L(fileLocation, null, true, true).renameTo(L);
                                StringBuilder sb = new StringBuilder();
                                sb.append(fileLocation.volume_id);
                                sb.append("_");
                                String l = op9.l(sb, fileLocation.local_id, "@50_50");
                                StringBuilder sb2 = new StringBuilder();
                                sb2.append(x.location.volume_id);
                                sb2.append("_");
                                String l2 = op9.l(sb2, x.location.local_id, "@50_50");
                                photo2 = photo;
                                vs5.z().O(l, l2, ws5.i(x, photo2), true);
                            } else {
                                photo2 = photo;
                            }
                            TLRPC.PhotoSize x2 = hf4.x(photo2.sizes, 800, false, null, false);
                            if (x2 != null && fileLocation2 != null) {
                                xi7Var2.getFileLoader().getClass();
                                File L2 = hf4.L(x2, null, true, true);
                                xi7Var2.getFileLoader().getClass();
                                hf4.L(fileLocation2, null, true, true).renameTo(L2);
                            }
                            if (videoSize != null && (str = this.c) != null) {
                                xi7Var2.getFileLoader().getClass();
                                new File(str).renameTo(hf4.L(videoSize, "mp4", true, true));
                            }
                            xi7Var2.U0(-this.d);
                        }
                    }
                    xi7Var2.Z3(updates, false);
                    bm.f3(new le7(xi7Var2, k75Var, (byte) 3));
                    return;
                }
                return;
            case 2:
                final h3b h3bVar = (h3b) obj5;
                final de deVar = (de) obj4;
                final TLRPC.Document document = (TLRPC.Document) obj3;
                final String str2 = (String) obj2;
                final String str3 = (String) obj;
                final String str4 = this.c;
                final long j = this.d;
                bm.f3(new Runnable() {
                    @Override
                    public final void run() {
                        throw new UnsupportedOperationException("Method not decompiled: defpackage.k0b.run():void");
                    }
                });
                return;
            default:
                final ndc ndcVar = (ndc) obj5;
                final pa7 pa7Var = (pa7) obj4;
                final e31 e31Var = (e31) obj3;
                final ji8 ji8Var = (ji8) obj2;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) obj;
                ndcVar.getClass();
                boolean z = tLObject instanceof TLRPC.TL_messages_translateResult;
                final String str5 = this.c;
                final long j2 = this.d;
                if (z) {
                    ArrayList<TLRPC.TL_textWithEntities> arrayList = ((TLRPC.TL_messages_translateResult) tLObject).result;
                    if (arrayList.size() <= 0) {
                        bm.f3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r8;
                                long j3 = j2;
                                ji8 ji8Var2 = ji8Var;
                                e31 e31Var2 = e31Var;
                                String str6 = str5;
                                pa7 pa7Var2 = pa7Var;
                                ndc ndcVar2 = ndcVar;
                                ndcVar2.getClass();
                                switch (b2) {
                                    case 0:
                                        TLRPC.Message message = pa7Var2.k;
                                        message.translatedToLanguage = str6;
                                        message.translatedText = null;
                                        ndcVar2.getMessagesStorage().a2(e31Var2.a, pa7Var2.k);
                                        ndcVar2.N.remove(e31Var2);
                                        bm.g3(ji8Var2, Math.max(0L, 400 - (System.currentTimeMillis() - j3)));
                                        return;
                                    default:
                                        TLRPC.Message message2 = pa7Var2.k;
                                        message2.translatedToLanguage = str6;
                                        message2.translatedText = null;
                                        ndcVar2.getMessagesStorage().a2(e31Var2.a, pa7Var2.k);
                                        ndcVar2.N.remove(e31Var2);
                                        bm.g3(ji8Var2, Math.max(0L, 400 - (System.currentTimeMillis() - j3)));
                                        return;
                                }
                            }
                        });
                        return;
                    } else {
                        bm.f3(new nj3(ndcVar, pa7Var, str5, tL_textWithEntities, arrayList.get(0), e31Var, ji8Var, j2));
                        return;
                    }
                }
                bm.f3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r8;
                        long j3 = j2;
                        ji8 ji8Var2 = ji8Var;
                        e31 e31Var2 = e31Var;
                        String str6 = str5;
                        pa7 pa7Var2 = pa7Var;
                        ndc ndcVar2 = ndcVar;
                        ndcVar2.getClass();
                        switch (b2) {
                            case 0:
                                TLRPC.Message message = pa7Var2.k;
                                message.translatedToLanguage = str6;
                                message.translatedText = null;
                                ndcVar2.getMessagesStorage().a2(e31Var2.a, pa7Var2.k);
                                ndcVar2.N.remove(e31Var2);
                                bm.g3(ji8Var2, Math.max(0L, 400 - (System.currentTimeMillis() - j3)));
                                return;
                            default:
                                TLRPC.Message message2 = pa7Var2.k;
                                message2.translatedToLanguage = str6;
                                message2.translatedText = null;
                                ndcVar2.getMessagesStorage().a2(e31Var2.a, pa7Var2.k);
                                ndcVar2.N.remove(e31Var2);
                                bm.g3(ji8Var2, Math.max(0L, 400 - (System.currentTimeMillis() - j3)));
                                return;
                        }
                    }
                });
                return;
        }
    }

    public xf7(xi7 xi7Var, TLRPC.TL_inputChatPhoto tL_inputChatPhoto, TLRPC.FileLocation fileLocation, TLRPC.FileLocation fileLocation2, String str, long j, k75 k75Var) {
        this.b = xi7Var;
        this.e = tL_inputChatPhoto;
        this.f = fileLocation;
        this.g = fileLocation2;
        this.c = str;
        this.d = j;
        this.h = k75Var;
    }

    public xf7(h3b h3bVar, de deVar, TLRPC.Document document, String str, String str2, String str3, long j) {
        this.b = h3bVar;
        this.e = deVar;
        this.f = document;
        this.c = str;
        this.g = str2;
        this.h = str3;
        this.d = j;
    }

    public xf7(ndc ndcVar, pa7 pa7Var, String str, e31 e31Var, ji8 ji8Var, long j, TLRPC.TL_textWithEntities tL_textWithEntities) {
        this.b = ndcVar;
        this.e = pa7Var;
        this.c = str;
        this.f = e31Var;
        this.g = ji8Var;
        this.d = j;
        this.h = tL_textWithEntities;
    }
}
