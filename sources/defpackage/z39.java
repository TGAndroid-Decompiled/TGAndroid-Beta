package defpackage;

import android.graphics.RectF;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.Stories.ProfileStoriesView;
public final class z39 {
    public final int a;
    public final ImageReceiver b;
    public int c;
    public boolean d;
    public float e;
    public final sn f;
    public final sn g;
    public final sn h;
    public float i;
    public float j;
    public float k;
    public final boolean l;
    public final RectF m;
    public final RectF n;

    public z39(ProfileStoriesView profileStoriesView, TL_stories.StoryItem storyItem) {
        TLRPC.Photo photo;
        ArrayList<TLRPC.PhotoSize> arrayList;
        sd0 sd0Var = new sd0((wie) null);
        ImageReceiver imageReceiver = new ImageReceiver(null);
        this.b = imageReceiver;
        this.c = 0;
        this.d = false;
        this.e = 1.0f;
        h63 h63Var = h63.h;
        this.f = new sn(420L, profileStoriesView, h63Var);
        this.g = new sn(420L, profileStoriesView, h63Var);
        this.h = new sn(420L, profileStoriesView, h63Var);
        this.m = new RectF();
        this.n = new RectF();
        this.a = storyItem.id;
        imageReceiver.o0(nm.M(200.0f));
        imageReceiver.n0(profileStoriesView);
        this.l = storyItem.media instanceof TLRPC.TL_messageMediaVideoStream;
        if (profileStoriesView.y) {
            imageReceiver.H();
        }
        a95[] a95VarArr = teb.a;
        TLRPC.MessageMedia messageMedia = storyItem.media;
        if (messageMedia instanceof TLRPC.TL_messageMediaVideoStream) {
            TLObject f2 = gj7.w1(imageReceiver.d).f2(storyItem.dialogId);
            sd0Var.n(f2);
            imageReceiver.S(f2, sd0Var, null);
            return;
        }
        if (messageMedia != null) {
            TLRPC.Document document = messageMedia.document;
            if (document != null) {
                imageReceiver.X(yt5.c(og4.y(document.thumbs, nm.M(25.0f), false, null, true), storyItem.media.document), "25_25", null, null, xt5.i(storyItem.media.document.thumbs), 0L, null, storyItem, 0);
                return;
            }
            photo = messageMedia.photo;
        } else {
            photo = null;
        }
        if (photo != null && (arrayList = photo.sizes) != null) {
            imageReceiver.W(null, null, yt5.i(og4.y(arrayList, nm.M(25.0f), false, null, true), photo), "25_25", null, null, xt5.i(photo.sizes), 0L, null, storyItem, 0);
        } else {
            imageReceiver.f();
        }
    }
}
