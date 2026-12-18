/*
 * Copyright (c) 2026 Kingsrook, LLC
 * SPDX-License-Identifier: Apache-2.0
 */

package com.kingsrook.qbits.help;


import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;


/*******************************************************************************
 ** Check the version visible to applications using the QBit.
 *******************************************************************************/
class ArtifactVersionTest
{
   /*******************************************************************************
    ** The Maven build supplies the expected version independently of the resource.
    *******************************************************************************/
   @Test
   void reportsTheBuiltVersion()
   {
      assertEquals(System.getProperty("qbit.artifactVersion"), new HelpQBitProducer().getQBitMetaData().getVersion());
   }
}
