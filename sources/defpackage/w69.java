package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.Stories.ProfileStoriesView;
public final class w69 extends ProfileStoriesView {
    public final Context x0;
    public final ProfileActivity y0;

    public w69(ProfileActivity profileActivity, Context context, int i, long j, boolean z, ff6 ff6Var, t69 t69Var, z6c z6cVar, Context context2) {
        super(context, i, j, z, ff6Var, t69Var, z6cVar);
        this.y0 = profileActivity;
        this.x0 = context2;
    }

    @Override
    public final void e(dv8 dv8Var) {
        TL_stories.PeerStories peerStories;
        TL_stories.PeerStories peerStories2;
        ProfileActivity profileActivity = this.y0;
        long a = profileActivity.a();
        uob S1 = profileActivity.getMessagesController().S1();
        boolean J = S1.J(a);
        Context context = this.x0;
        if (!J && !S1.L(a) && !S1.P(a)) {
            TLRPC.UserFull userFull = profileActivity.z2;
            if (userFull != null && (peerStories2 = userFull.stories) != null && !peerStories2.stories.isEmpty() && profileActivity.h1 != profileActivity.getUserConfig().n) {
                profileActivity.getOrCreateStoryViewer().I(context, profileActivity.z2.stories, dv8Var);
                return;
            }
            TLRPC.ChatFull chatFull = profileActivity.y2;
            if (chatFull != null && (peerStories = chatFull.stories) != null && !peerStories.stories.isEmpty()) {
                profileActivity.getOrCreateStoryViewer().I(context, profileActivity.y2.stories, dv8Var);
                return;
            } else {
                profileActivity.g2();
                return;
            }
        }
        profileActivity.getOrCreateStoryViewer().H(context, a, dv8Var);
    }
}
