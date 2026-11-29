package defpackage;

import android.graphics.RectF;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.Stories.ProfileStoriesView;
public final class xx8 {
    public final int a;
    public final ImageReceiver b;
    public int c;
    public boolean d;
    public float e;
    public final mn f;
    public final mn g;
    public final mn h;
    public float i;
    public float j;
    public float k;
    public final boolean l;
    public final RectF m;
    public final RectF n;

    public xx8(ProfileStoriesView profileStoriesView, TL_stories.StoryItem storyItem) {
        TLRPC.Photo photo;
        ArrayList<TLRPC.PhotoSize> arrayList;
        rc0 rc0Var = new rc0((wqb) null);
        ImageReceiver imageReceiver = new ImageReceiver(null);
        this.b = imageReceiver;
        this.c = 0;
        this.d = false;
        this.e = 1.0f;
        r53 r53Var = r53.h;
        this.f = new mn(420L, profileStoriesView, r53Var);
        this.g = new mn(420L, profileStoriesView, r53Var);
        this.h = new mn(420L, profileStoriesView, r53Var);
        this.m = new RectF();
        this.n = new RectF();
        this.a = storyItem.id;
        imageReceiver.q0(hm.L(200.0f));
        imageReceiver.p0(profileStoriesView);
        this.l = storyItem.media instanceof TLRPC.TL_messageMediaVideoStream;
        if (profileStoriesView.y) {
            imageReceiver.I();
        }
        g35[] g35VarArr = q9b.a;
        TLRPC.MessageMedia messageMedia = storyItem.media;
        if (messageMedia instanceof TLRPC.TL_messageMediaVideoStream) {
            TLObject c2 = ye7.t1(imageReceiver.d).c2(storyItem.dialogId);
            rc0Var.k(c2);
            imageReceiver.U(c2, rc0Var, null);
            return;
        }
        if (messageMedia != null) {
            TLRPC.Document document = messageMedia.document;
            if (document != null) {
                imageReceiver.Z(ep5.c(ad4.w(document.thumbs, hm.L(25.0f), false, null, true), storyItem.media.document), "25_25", null, null, dp5.i(storyItem.media.document.thumbs), 0L, null, storyItem, 0);
                return;
            }
            photo = messageMedia.photo;
        } else {
            photo = null;
        }
        if (photo != null && (arrayList = photo.sizes) != null) {
            imageReceiver.Y(null, null, ep5.i(ad4.w(arrayList, hm.L(25.0f), false, null, true), photo), "25_25", null, null, dp5.i(photo.sizes), 0L, null, storyItem, 0);
        } else {
            imageReceiver.f();
        }
    }
}
