package defpackage;

import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.tl.TL_stories;
public abstract class wcb {
    public static void a(TL_stories.StoryItem storyItem, NativeByteBuffer nativeByteBuffer) {
        if (nativeByteBuffer == null) {
            return;
        }
        int readInt32 = nativeByteBuffer.readInt32(true);
        if (readInt32 == 1) {
            new vcb(storyItem).readParams(nativeByteBuffer, true);
        } else {
            kk4.j(mm9.j(readInt32, "(story) can't read params version = "));
        }
    }

    public static NativeByteBuffer b(TL_stories.StoryItem storyItem) {
        if (storyItem.detectedLng == null && storyItem.translatedLng == null && !storyItem.translated && storyItem.translatedText == null) {
            return null;
        }
        vcb vcbVar = new vcb(storyItem);
        try {
            NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(vcbVar.getObjectSize());
            vcbVar.serializeToStream(nativeByteBuffer);
            return nativeByteBuffer;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
