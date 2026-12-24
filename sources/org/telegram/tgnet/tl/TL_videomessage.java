package org.telegram.tgnet.tl;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
public class TL_videomessage {

    public static class TL_rect extends TLObject {
        public static final int constructor = 767576119;
        public int h;
        public int w;
        public int x;
        public int y;

        public static TL_rect TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            TL_rect tL_rect;
            if (i != 767576119) {
                tL_rect = null;
            } else {
                tL_rect = new TL_rect();
            }
            return (TL_rect) TLObject.TLdeserialize(TL_rect.class, tL_rect, inputSerializedData, i, z);
        }

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.x = inputSerializedData.readInt32(z);
            this.y = inputSerializedData.readInt32(z);
            this.w = inputSerializedData.readInt32(z);
            this.h = inputSerializedData.readInt32(z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(767576119);
            outputSerializedData.writeInt32(this.x);
            outputSerializedData.writeInt32(this.y);
            outputSerializedData.writeInt32(this.w);
            outputSerializedData.writeInt32(this.h);
        }
    }

    public static class TL_videoMessageDisplayMetadata extends TLObject {
        public static final int constructor = -735180565;
        public ArrayList<TL_videoMessageTrackEvent> events = new ArrayList<>();

        public static TL_videoMessageDisplayMetadata TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            TL_videoMessageDisplayMetadata tL_videoMessageDisplayMetadata;
            if (i != -735180565) {
                tL_videoMessageDisplayMetadata = null;
            } else {
                tL_videoMessageDisplayMetadata = new TL_videoMessageDisplayMetadata();
            }
            return (TL_videoMessageDisplayMetadata) TLObject.TLdeserialize(TL_videoMessageDisplayMetadata.class, tL_videoMessageDisplayMetadata, inputSerializedData, i, z);
        }

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.events = Vector.deserialize(inputSerializedData, new cub((byte) 11), z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-735180565);
            Vector.serialize(outputSerializedData, this.events);
        }
    }

    public static class TL_videoMessageMappedTrack extends TLObject {
        public static final int constructor = -973837270;
        public TL_rect rect;

        public static TL_videoMessageMappedTrack TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            TL_videoMessageMappedTrack tL_videoMessageMappedTrack;
            if (i != -973837270) {
                tL_videoMessageMappedTrack = null;
            } else {
                tL_videoMessageMappedTrack = new TL_videoMessageMappedTrack();
            }
            return (TL_videoMessageMappedTrack) TLObject.TLdeserialize(TL_videoMessageMappedTrack.class, tL_videoMessageMappedTrack, inputSerializedData, i, z);
        }

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.rect = TL_rect.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-973837270);
            this.rect.serializeToStream(outputSerializedData);
        }
    }

    public static class TL_videoMessageShapeCircle extends VideoMessageShape {
        public static final int constructor = -350921608;

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-350921608);
        }
    }

    public static class TL_videoMessageShapeHeart extends VideoMessageShape {
        public static final int constructor = -613324265;

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-613324265);
        }
    }

    public static class TL_videoMessageShapeHexagon extends VideoMessageShape {
        public static final int constructor = 1065266307;

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(1065266307);
        }
    }

    public static class TL_videoMessageShapeSquircle extends VideoMessageShape {
        public static final int constructor = -405400550;

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-405400550);
        }
    }

    public static class TL_videoMessageTrackEvent extends TLObject {
        public static final int constructor = -1083010565;
        public VideoMessageTrackEventData data;
        public int flags;
        public boolean instant;
        public long pts;

        public static TL_videoMessageTrackEvent TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            TL_videoMessageTrackEvent tL_videoMessageTrackEvent;
            if (i != -1083010565) {
                tL_videoMessageTrackEvent = null;
            } else {
                tL_videoMessageTrackEvent = new TL_videoMessageTrackEvent();
            }
            return (TL_videoMessageTrackEvent) TLObject.TLdeserialize(TL_videoMessageTrackEvent.class, tL_videoMessageTrackEvent, inputSerializedData, i, z);
        }

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.instant = TLObject.hasFlag(readInt32, 1);
            this.pts = inputSerializedData.readInt64(z);
            this.data = VideoMessageTrackEventData.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-1083010565);
            int flag = TLObject.setFlag(this.flags, 1, this.instant);
            this.flags = flag;
            outputSerializedData.writeInt32(flag);
            outputSerializedData.writeInt64(this.pts);
            this.data.serializeToStream(outputSerializedData);
        }
    }

    public static class TL_videoMessageTrackEventDataLayout extends VideoMessageTrackEventData {
        public static final int constructor = 1444392330;
        public int flags;
        public boolean pip;
        public boolean swapped;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.swapped = TLObject.hasFlag(readInt32, 1);
            this.pip = TLObject.hasFlag(this.flags, 2);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(1444392330);
            int flag = TLObject.setFlag(this.flags, 1, this.swapped);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 2, this.pip);
            this.flags = flag2;
            outputSerializedData.writeInt32(flag2);
        }
    }

    public static class TL_videoMessageTrackEventDataPipCorner extends VideoMessageTrackEventData {
        public static final int constructor = 606318265;
        public boolean bottom;
        public int flags;
        public boolean left;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.left = TLObject.hasFlag(readInt32, 1);
            this.bottom = TLObject.hasFlag(this.flags, 2);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(606318265);
            int flag = TLObject.setFlag(this.flags, 1, this.left);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 2, this.bottom);
            this.flags = flag2;
            outputSerializedData.writeInt32(flag2);
        }
    }

    public static class TL_videoMessageTrackEventDataPipMove extends VideoMessageTrackEventData {
        public static final int constructor = -789430660;
        public int x;
        public int y;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.x = inputSerializedData.readInt32(z);
            this.y = inputSerializedData.readInt32(z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-789430660);
            outputSerializedData.writeInt32(this.x);
            outputSerializedData.writeInt32(this.y);
        }
    }

    public static class TL_videoMessageTrackEventDataShape extends VideoMessageTrackEventData {
        public static final int constructor = 395493234;
        public VideoMessageShape shape;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.shape = VideoMessageShape.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(395493234);
            this.shape.serializeToStream(outputSerializedData);
        }
    }

    public static class TL_videoMessageTrackEventDataTrackMap extends VideoMessageTrackEventData {
        public static final int constructor = -324598041;
        public int flags;
        public TL_videoMessageMappedTrack primary;
        public TL_videoMessageMappedTrack secondary;

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.flags = inputSerializedData.readInt32(z);
            this.primary = TL_videoMessageMappedTrack.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.secondary = TL_videoMessageMappedTrack.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            }
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            boolean z;
            outputSerializedData.writeInt32(-324598041);
            int i = this.flags;
            if (this.secondary != null) {
                z = true;
            } else {
                z = false;
            }
            int flag = TLObject.setFlag(i, 1, z);
            this.flags = flag;
            outputSerializedData.writeInt32(flag);
            this.primary.serializeToStream(outputSerializedData);
            if (TLObject.hasFlag(this.flags, 1)) {
                this.secondary.serializeToStream(outputSerializedData);
            }
        }
    }

    public static abstract class VideoMessageShape extends TLObject {
        public static VideoMessageShape TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            return (VideoMessageShape) TLObject.TLdeserialize(VideoMessageShape.class, fromConstructor(i), inputSerializedData, i, z);
        }

        private static VideoMessageShape fromConstructor(int i) {
            switch (i) {
                case -613324265:
                    return new TL_videoMessageShapeHeart();
                case -405400550:
                    return new TL_videoMessageShapeSquircle();
                case -350921608:
                    return new TL_videoMessageShapeCircle();
                case 1065266307:
                    return new TL_videoMessageShapeHexagon();
                default:
                    return null;
            }
        }
    }

    public static abstract class VideoMessageTrackEventData extends TLObject {
        public static VideoMessageTrackEventData TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            return (VideoMessageTrackEventData) TLObject.TLdeserialize(VideoMessageTrackEventData.class, fromConstructor(i), inputSerializedData, i, z);
        }

        private static VideoMessageTrackEventData fromConstructor(int i) {
            switch (i) {
                case -789430660:
                    return new TL_videoMessageTrackEventDataPipMove();
                case -324598041:
                    return new TL_videoMessageTrackEventDataTrackMap();
                case 395493234:
                    return new TL_videoMessageTrackEventDataShape();
                case 606318265:
                    return new TL_videoMessageTrackEventDataPipCorner();
                case 1444392330:
                    return new TL_videoMessageTrackEventDataLayout();
                default:
                    return null;
            }
        }
    }
}
