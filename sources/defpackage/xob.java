package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class xob extends TL_stories.StoryItem {
    public final zob a;

    public xob(zob zobVar, long j, q1c q1cVar) {
        this.a = zobVar;
        this.dialogId = j;
        TLRPC.MessageMedia messageMedia = q1cVar.media;
        this.media = messageMedia;
        TLRPC.Document document = messageMedia.document;
        if (document != null) {
            document.date = q1cVar.date;
            return;
        }
        TLRPC.Photo photo = messageMedia.photo;
        if (photo != null) {
            photo.date = q1cVar.date;
        }
    }
}
