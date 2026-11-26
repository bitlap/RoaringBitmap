package org.bitlap.roaringbitmap.realdata.state;

import static org.bitlap.roaringbitmap.RealDataset.CENSUS1881;
import static org.bitlap.roaringbitmap.RealDataset.CENSUS1881_SRT;
import static org.bitlap.roaringbitmap.RealDataset.CENSUS_INCOME;
import static org.bitlap.roaringbitmap.RealDataset.CENSUS_INCOME_SRT;
import static org.bitlap.roaringbitmap.RealDataset.DIMENSION_003;
import static org.bitlap.roaringbitmap.RealDataset.DIMENSION_008;
import static org.bitlap.roaringbitmap.RealDataset.DIMENSION_033;
import static org.bitlap.roaringbitmap.RealDataset.USCENSUS2000;
import static org.bitlap.roaringbitmap.RealDataset.WEATHER_SEPT_85;
import static org.bitlap.roaringbitmap.RealDataset.WEATHER_SEPT_85_SRT;
import static org.bitlap.roaringbitmap.RealDataset.WIKILEAKS_NOQUOTES;
import static org.bitlap.roaringbitmap.RealDataset.WIKILEAKS_NOQUOTES_SRT;

import org.bitlap.roaringbitmap.RoaringBitmap;
import org.bitlap.roaringbitmap.ZipRealDataRetriever;
import org.bitlap.roaringbitmap.buffer.ImmutableRoaringBitmap;

import org.openjdk.jmh.annotations.Level;
import org.openjdk.jmh.annotations.Param;
import org.openjdk.jmh.annotations.Scope;
import org.openjdk.jmh.annotations.Setup;
import org.openjdk.jmh.annotations.State;

import java.util.Arrays;
import java.util.stream.StreamSupport;

@State(Scope.Benchmark)
public class RealDataRoaringBitmaps {

  @Param({ // putting the data sets in alpha. order
    CENSUS_INCOME,
    CENSUS1881,
    DIMENSION_008,
    DIMENSION_003,
    DIMENSION_033,
    USCENSUS2000,
    WEATHER_SEPT_85,
    WIKILEAKS_NOQUOTES,
    CENSUS_INCOME_SRT,
    CENSUS1881_SRT,
    WEATHER_SEPT_85_SRT,
    WIKILEAKS_NOQUOTES_SRT
  })
  public String dataset;

  RoaringBitmap[] bitmaps;
  ImmutableRoaringBitmap[] immutableRoaringBitmaps;

  @Setup(Level.Trial)
  public void setup() throws Exception {
    ZipRealDataRetriever dataRetriever = new ZipRealDataRetriever(dataset);
    bitmaps =
        StreamSupport.stream(dataRetriever.fetchBitPositions().spliterator(), false)
            .map(RoaringBitmap::bitmapOf)
            .toArray(RoaringBitmap[]::new);
    immutableRoaringBitmaps =
        Arrays.stream(bitmaps)
            .map(RoaringBitmap::toMutableRoaringBitmap)
            .toArray(ImmutableRoaringBitmap[]::new);
  }

  public RoaringBitmap[] getBitmaps() {
    return bitmaps;
  }

  public ImmutableRoaringBitmap[] getImmutableRoaringBitmaps() {
    return immutableRoaringBitmaps;
  }
}
