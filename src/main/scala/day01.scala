package aoc
package solutions
package day01

import scala.util.chaining.*
import aoc.common.{live, sample, onNewLine}

def testIt(): Unit =
  "day01".live pipe onNewLine pipe println

@main def part1(): Unit =
  testIt()
