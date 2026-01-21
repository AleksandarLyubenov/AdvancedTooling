#ifndef ISORTER_HPP
#define ISORTER_HPP

#include <vector>
#include <string>

class ISorter {
public:
    virtual void sort(std::vector<int>& data) = 0; // Pure virtual sort method
    virtual std::string name() const = 0; // Name of the algorithm
    virtual ~ISorter() = default; // Virtual destructor
};

#endif // ISORTER_HPP
